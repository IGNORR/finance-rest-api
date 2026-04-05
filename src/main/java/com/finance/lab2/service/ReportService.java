package com.finance.lab2.service;

import com.finance.lab2.dto.AccountResponseDTO;
import com.finance.lab2.dto.ReportResponseDTO;
import com.finance.lab2.dto.ReportTransactionDTO;
import com.finance.lab2.dto.UserReportDTO;
import com.finance.lab2.model.Account;
import com.finance.lab2.model.Transaction;
import com.finance.lab2.repository.AccountRepository;
import com.finance.lab2.repository.TransactionRepository;
import com.finance.lab2.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public ReportService(TransactionRepository transactionRepository,
                         AccountRepository accountRepository,
                         UserRepository userRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    public ReportResponseDTO generateAccountReport(Long accountId, LocalDate startDate, LocalDate endDate) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Рахунок з ID " + accountId + " не знайдено"));

        List<Transaction> transactions;

        if (startDate != null && endDate != null) {
            LocalDateTime start = startDate.atStartOfDay();
            LocalDateTime end = endDate.atTime(23, 59, 59);
            transactions = transactionRepository.findTransactionsByAccountAndPeriod(accountId, start, end);
        } else {
            transactions = transactionRepository.findByFromAccountIdOrToAccountId(accountId, accountId);
        }

        double inflow = 0;
        double outflow = 0;
        List<ReportTransactionDTO> transactionDetails = new ArrayList<>();

        for (Transaction t : transactions) {
            boolean isIncome = t.getToAccount().getId().equals(accountId);
            String type;
            String counterparty;
            double amount;

            if (isIncome) {
                type = "INCOME";
                counterparty = t.getFromAccount().getAccountNumber();
                amount = (t.getReceivedAmount() != null) ? t.getReceivedAmount() : t.getAmount();
                inflow += amount;
            } else {
                type = "EXPENSE";
                counterparty = t.getToAccount().getAccountNumber();
                amount = t.getAmount();
                outflow += amount;
            }

            transactionDetails.add(new ReportTransactionDTO(
                    t.getId(),
                    t.getTimestamp(),
                    type,
                    counterparty,
                    round(amount)
            ));
        }

        return new ReportResponseDTO(
                accountId,
                account.getAccountNumber(),
                account.getCurrency().getCode(),
                round(inflow),
                round(outflow),
                round(account.getBalance()),
                LocalDateTime.now(),
                transactionDetails
        );
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    public UserReportDTO generateUserGeneralReport(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Користувача з ID " + userId + " не знайдено"));

        List<Account> userAccounts = accountRepository.findAll().stream()
                .filter(a -> a.getUser().getId().equals(userId))
                .toList();

        List<AccountResponseDTO> accountSummaries = userAccounts.stream()
                .map(a -> new AccountResponseDTO(
                        a.getId(),
                        a.getAccountNumber(),
                        round(a.getBalance()),
                        a.getCurrency().getCode(),
                        a.getUser().getId()
                ))
                .toList();

        Map<String, Double> balances = userAccounts.stream()
                .collect(Collectors.groupingBy(
                        a -> a.getCurrency().getCode(),
                        Collectors.summingDouble(a -> round(a.getBalance()))
                ));

        return new UserReportDTO(
                userId,
                userAccounts.size(),
                LocalDateTime.now(),
                balances,
                accountSummaries
        );
    }
}