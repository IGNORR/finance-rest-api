package com.finance.lab2.service;

import com.finance.lab2.model.Account;
import com.finance.lab2.model.Currency;
import com.finance.lab2.model.User;
import com.finance.lab2.repository.AccountRepository;
import com.finance.lab2.repository.CurrencyRepository;
import com.finance.lab2.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final CurrencyRepository currencyRepository;

    public AccountService(AccountRepository accountRepository,
                          UserRepository userRepository,
                          CurrencyRepository currencyRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
        this.currencyRepository = currencyRepository;
    }

    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }

    public Account getById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Рахунок з ID " + id + " не знайдено"));
    }

    public Account createAccount(String accountNumber, Double balance, String currencyCode, Long userId) {
        if (accountRepository.existsByAccountNumber(accountNumber)) {
            throw new IllegalArgumentException("Рахунок з номером " + accountNumber + " вже існує");
        }

        User owner = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Користувача з ID " + userId + " не знайдено"));

        Currency currency = currencyRepository.findByCode(currencyCode.toUpperCase())
                .orElseThrow(() -> new RuntimeException("Валюту " + currencyCode + " не підтримується"));

        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setBalance(balance);
        account.setUser(owner);
        account.setCurrency(currency);

        return accountRepository.save(account);
    }

    public Account updateAccount(Long id, String accountNumber, Double balance) {
        Account existing = getById(id);

        if (!existing.getAccountNumber().equals(accountNumber) && accountRepository.existsByAccountNumber(accountNumber)) {
            throw new IllegalArgumentException("Номер рахунку " + accountNumber + " вже зайнятий");
        }

        existing.setAccountNumber(accountNumber);
        existing.setBalance(balance);

        return accountRepository.save(existing);
    }

    public void deleteAccount(Long id) {
        if (!accountRepository.existsById(id)) {
            throw new RuntimeException("Неможливо видалити: Рахунок з ID " + id + " не знайдено");
        }
        accountRepository.deleteById(id);
    }
}