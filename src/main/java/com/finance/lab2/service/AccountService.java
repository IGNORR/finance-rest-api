package com.finance.lab2.service;

import com.finance.lab2.model.Account;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {

    private final List<Account> accounts = new ArrayList<>();
    private Long nextId = 1L;

    public List<Account> getAllAccounts() {
        return accounts;
    }

    public Optional<Account> getAccountById(Long id) {
        return accounts.stream()
                .filter(account -> account.getId().equals(id))
                .findFirst();
    }

    public Account createAccount(Account account) {
        account.setId(nextId++);
        accounts.add(account);
        return account;
    }
}