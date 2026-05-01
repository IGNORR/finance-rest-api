package com.lab4.transaction_service.service;

import com.lab4.transaction_service.model.Transaction;
import com.lab4.transaction_service.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final RestTemplate restTemplate;

    @Value("${account.service.url}")
    private String accountServiceUrl;

    @Value("${fraud.service.url}")
    private String fraudServiceUrl;

    public TransactionService(TransactionRepository transactionRepository, RestTemplate restTemplate) {
        this.transactionRepository = transactionRepository;
        this.restTemplate = restTemplate;
    }

    public Transaction processTransfer(Long fromId, Long toId, Double amount) {
        if (fromId.equals(toId)) {
            throw new IllegalArgumentException("Не можна переказувати гроші самому собі");
        }

        Map fromAccount = getAccount(fromId);
        Map toAccount = getAccount(toId);

        Double balance = ((Number) fromAccount.get("balance")).doubleValue();
        if (balance < amount) {
            throw new IllegalArgumentException("Недостатньо коштів! Баланс: " + balance);
        }

        try {
            Map limit = restTemplate.getForObject(
                    accountServiceUrl + "/api/limits/account/" + fromId,
                    Map.class
            );
            if (limit != null) {
                Double dailyLimit = ((Number) limit.get("dailyLimitAmount")).doubleValue();
                if (amount > dailyLimit) {
                    throw new IllegalArgumentException("Перевищено ліміт! Максимум: " + dailyLimit);
                }
            }
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("Не вдалось отримати ліміт: " + e.getMessage());
        }

        LocalDateTime fiveMinutesAgo = LocalDateTime.now().minusMinutes(5);
        long recentCount = transactionRepository.countByFromAccountIdAndTimestampAfter(fromId, fiveMinutesAgo);
        if (recentCount >= 3) {
            throw new IllegalArgumentException("Блокування: більше 3 переказів за 5 хв. Спробуйте пізніше.");
        }

        try {
            Boolean isFraud = restTemplate.postForObject(
                    fraudServiceUrl + "/api/fraud/check",
                    Map.of("fromAccountId", fromId, "toAccountId", toId, "amount", amount),
                    Boolean.class
            );
            if (Boolean.TRUE.equals(isFraud)) {
                throw new IllegalArgumentException("Транзакцію заблоковано службою безпеки.");
            }
        } catch (IllegalArgumentException e) {
            throw e;
        } catch (ResourceAccessException e) {
            System.out.println("Fraud service недоступний, пропускаємо перевірку");
        }

        String fromCurrency = (String) fromAccount.get("currency");
        String toCurrency = (String) toAccount.get("currency");
        Double receivedAmount = amount;

        if (!fromCurrency.equals(toCurrency)) {
            Double fromRate = getCurrencyRate(fromCurrency);
            Double toRate = getCurrencyRate(toCurrency);
            receivedAmount = Math.round((amount * fromRate / toRate) * 100.0) / 100.0;
        }

        Transaction transaction = new Transaction();
        transaction.setFromAccountId(fromId);
        transaction.setToAccountId(toId);
        transaction.setAmount(amount);
        transaction.setReceivedAmount(receivedAmount);
        transaction.setStatus(Transaction.TransactionStatus.SUCCESS);

        Transaction saved = transactionRepository.save(transaction);

        try {
            Double newFromBalance = Math.round((balance - amount) * 100.0) / 100.0;
            Double toBalance = ((Number) toAccount.get("balance")).doubleValue();
            Double newToBalance = Math.round((toBalance + receivedAmount) * 100.0) / 100.0;

            restTemplate.put(
                    accountServiceUrl + "/api/accounts/" + fromId + "/balance",
                    Map.of("balance", newFromBalance)
            );
            restTemplate.put(
                    accountServiceUrl + "/api/accounts/" + toId + "/balance",
                    Map.of("balance", newToBalance)
            );
        } catch (Exception e) {
            System.out.println("Не вдалось оновити баланс: " + e.getMessage());
        }

        return saved;
    }

    public Page<Transaction> getAllTransactions(Pageable pageable) {
        return transactionRepository.findAll(pageable);
    }

    public List<Transaction> getByAccountId(Long accountId) {
        return transactionRepository.findByFromAccountIdOrToAccountId(accountId, accountId);
    }

    private Map getAccount(Long accountId) {
        try {
            return restTemplate.getForObject(
                    accountServiceUrl + "/api/accounts/" + accountId,
                    Map.class
            );
        } catch (HttpClientErrorException e) {
            throw new RuntimeException("Рахунок з ID " + accountId + " не знайдено");
        } catch (ResourceAccessException e) {
            throw new RuntimeException("Account service недоступний");
        }
    }

    private Double getCurrencyRate(String code) {
        try {
            Map currency = restTemplate.getForObject(
                    accountServiceUrl + "/api/currencies/code/" + code,
                    Map.class
            );
            return ((Number) currency.get("exchangeRate")).doubleValue();
        } catch (Exception e) {
            System.out.println("Не вдалось отримати курс валюти " + code + ": " + e.getMessage());
            return 1.0;
        }
    }
}