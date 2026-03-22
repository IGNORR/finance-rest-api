package com.finance.lab2.service;

import com.finance.lab2.model.Account;
import com.finance.lab2.model.Transaction;
import com.finance.lab2.repository.AccountRepository;
import com.finance.lab2.repository.LimitRepository;
import com.finance.lab2.repository.TransactionRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final LimitRepository limitRepository;

    public TransactionService(TransactionRepository transactionRepository,
                              AccountRepository accountRepository,
                              LimitRepository limitRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.limitRepository = limitRepository;
    }

    @Transactional
    public Transaction processTransfer(Long fromId, Long toId, Double amount) {
        Account fromAccount = accountRepository.findById(fromId)
                .orElseThrow(() -> new RuntimeException("Відправника не знайдено"));
        Account toAccount = accountRepository.findById(toId)
                .orElseThrow(() -> new RuntimeException("Отримувача не знайдено"));

        if (fromId.equals(toId)) {
            throw new RuntimeException("Не можна переказувати гроші самому собі");
        }

        if (fromAccount.getBalance() < amount) {
            throw new RuntimeException("Недостатньо коштів! Баланс: " + fromAccount.getBalance());
        }

        limitRepository.findByAccountIdAndActiveTrue(fromId).ifPresent(limit -> {
            if (amount > limit.getDailyLimitAmount()) {
                throw new RuntimeException("Перевищено ліміт! Максимум: " + limit.getDailyLimitAmount());
            }
        });

        Double amountToReceive = amount;

        if (!fromAccount.getCurrency().getCode().equals(toAccount.getCurrency().getCode())) {
            Double fromRate = fromAccount.getCurrency().getExchangeRate();
            Double toRate = toAccount.getCurrency().getExchangeRate();
            amountToReceive = (amount * fromRate) / toRate;
            amountToReceive = Math.round(amountToReceive * 100.0) / 100.0;
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amountToReceive);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);

        Transaction transaction = new Transaction();
        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        transaction.setAmount(amount);
        transaction.setReceivedAmount(amountToReceive);
        transaction.setTimestamp(LocalDateTime.now());

        return transactionRepository.save(transaction);
    }

    // ОНОВЛЕНИЙ МЕТОД: Тепер приймає Pageable і повертає Page
    public Page<Transaction> getAllTransactions(Pageable pageable) {
        return transactionRepository.findAll(pageable);
    }
}