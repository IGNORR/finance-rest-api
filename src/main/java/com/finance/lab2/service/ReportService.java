package com.finance.lab2.service;

import com.finance.lab2.dto.ReportResponseDTO;
import com.finance.lab2.dto.UserReportDTO;
import com.finance.lab2.model.Account;
import com.finance.lab2.model.Transaction;
import com.finance.lab2.repository.AccountRepository;
import com.finance.lab2.repository.TransactionRepository;
import com.finance.lab2.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final UserRepository userRepository; // Додали репозиторій користувачів

    public ReportService(TransactionRepository transactionRepository,
                         AccountRepository accountRepository,
                         UserRepository userRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
    }

    // Звіт по конкретному рахунку
    public ReportResponseDTO generateAccountReport(Long accountId) {
        // Перевіряємо, чи існує рахунок
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Рахунок з ID " + accountId + " не знайдено"));

        List<Transaction> transactions = transactionRepository.findByFromAccountIdOrToAccountId(accountId, accountId);

        double inflow = 0;
        double outflow = 0;

        for (Transaction t : transactions) {
            if (t.getToAccount().getId().equals(accountId)) {
                // Дохід: беремо конвертовану суму (якщо є)
                inflow += (t.getReceivedAmount() != null) ? t.getReceivedAmount() : t.getAmount();
            } else {
                // Витрата: беремо суму списання
                outflow += t.getAmount();
            }
        }

        return new ReportResponseDTO(
                accountId,
                account.getAccountNumber(),
                inflow,
                outflow,
                account.getBalance(),
                LocalDateTime.now()
        );
    }

    // Загальний мультивалютний звіт по користувачу
    public UserReportDTO generateUserGeneralReport(Long userId) {
        // 1. Перевіряємо, чи існує користувач взагалі (якщо ні — кидаємо 404)
        userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Користувача з ID " + userId + " не знайдено"));

        // 2. Якщо користувач існує, шукаємо всі його рахунки
        List<Account> userAccounts = accountRepository.findAll().stream()
                .filter(a -> a.getUser().getId().equals(userId))
                .toList();

        // 3. Групуємо баланси за кодом валюти
        Map<String, Double> balances = userAccounts.stream()
                .collect(Collectors.groupingBy(
                        a -> a.getCurrency().getCode(),
                        Collectors.summingDouble(Account::getBalance)
                ));

        return new UserReportDTO(
                userId,
                userAccounts.size(),
                balances
        );
    }
}