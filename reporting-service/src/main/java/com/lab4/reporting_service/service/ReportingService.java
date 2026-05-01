package com.lab4.reporting_service.service;

import com.lab4.reporting_service.dto.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReportingService {

    private final RestTemplate restTemplate;

    @Value("${transaction.service.url}")
    private String transactionServiceUrl;

    @Value("${account.service.url}")
    private String accountServiceUrl;

    public ReportingService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Cacheable(value = "accountReports", key = "#accountId")
    public ReportResponseDTO generateAccountReport(Long accountId) {
        ReportResponseDTO report = new ReportResponseDTO();
        report.setAccountId(accountId);
        report.setGeneratedAt(LocalDateTime.now());

        try {
            Map account = restTemplate.getForObject(
                    accountServiceUrl + "/api/accounts/" + accountId,
                    Map.class
            );
            Double currentBalance = account != null
                    ? ((Number) account.get("balance")).doubleValue()
                    : 0.0;
            report.setCurrentBalance(currentBalance);

            ResponseEntity<List<TransactionDTO>> response = restTemplate.exchange(
                    transactionServiceUrl + "/api/transactions/account/" + accountId,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<TransactionDTO>>() {}
            );

            List<TransactionDTO> txList = response.getBody() != null
                    ? response.getBody()
                    : Collections.emptyList();

            double inflow = 0;
            double outflow = 0;
            List<ReportTransactionDTO> details = new ArrayList<>();

            for (TransactionDTO t : txList) {
                boolean isIncome = t.getToAccountId().equals(accountId);
                String type;
                String counterparty;
                double amount;

                if (isIncome) {
                    type = "INCOME";
                    counterparty = String.valueOf(t.getFromAccountId());
                    amount = t.getReceivedAmount() != null ? t.getReceivedAmount() : t.getAmount();
                    inflow += amount;
                } else {
                    type = "EXPENSE";
                    counterparty = String.valueOf(t.getToAccountId());
                    amount = t.getAmount();
                    outflow += amount;
                }

                details.add(new ReportTransactionDTO(
                        t.getId(),
                        t.getTimestamp(),
                        type,
                        counterparty,
                        round(amount)
                ));
            }

            report.setTotalInflow(round(inflow));
            report.setTotalOutflow(round(outflow));
            report.setTransactions(details);

        } catch (ResourceAccessException e) {
            report.setCurrentBalance(0.0);
            report.setTotalInflow(0.0);
            report.setTotalOutflow(0.0);
            report.setTransactions(Collections.emptyList());
        }

        return report;
    }

    @Cacheable(value = "userReports", key = "#userId")
    public UserReportDTO generateUserReport(Long userId) {
        UserReportDTO report = new UserReportDTO();
        report.setUserId(userId);
        report.setGeneratedAt(LocalDateTime.now());

        try {
            ResponseEntity<List<AccountDTO>> response = restTemplate.exchange(
                    accountServiceUrl + "/api/accounts",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<AccountDTO>>() {}
            );

            List<AccountDTO> allAccounts = response.getBody() != null
                    ? response.getBody()
                    : Collections.emptyList();

            List<AccountDTO> userAccounts = allAccounts.stream()
                    .filter(a -> a.getUserId().equals(userId))
                    .collect(Collectors.toList());

            report.setTotalAccounts(userAccounts.size());
            report.setAccounts(userAccounts);

            Map<String, Double> balancesByCurrency = userAccounts.stream()
                    .collect(Collectors.groupingBy(
                            AccountDTO::getCurrency,
                            Collectors.summingDouble(a -> round(a.getBalance()))
                    ));

            report.setTotalBalancesByCurrency(balancesByCurrency);

        } catch (ResourceAccessException e) {
            report.setTotalAccounts(0);
            report.setAccounts(Collections.emptyList());
            report.setTotalBalancesByCurrency(Collections.emptyMap());
        }

        return report;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    @Scheduled(fixedRate = 15 * 60 * 1000)
    @CacheEvict(value = {"accountReports", "userReports"}, allEntries = true)
    public void evictAllReportCaches() {
    }
}