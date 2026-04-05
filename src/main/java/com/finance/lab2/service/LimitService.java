package com.finance.lab2.service;

import com.finance.lab2.model.Account;
import com.finance.lab2.model.Limit;
import com.finance.lab2.repository.AccountRepository;
import com.finance.lab2.repository.LimitRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LimitService {

    private final LimitRepository limitRepository;
    private final AccountRepository accountRepository;

    public LimitService(LimitRepository limitRepository, AccountRepository accountRepository) {
        this.limitRepository = limitRepository;
        this.accountRepository = accountRepository;
    }

    public List<Limit> getAllLimits() {
        return limitRepository.findAll();
    }

    public Limit getById(Long id) {
        return limitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ліміт з ID " + id + " не знайдено"));
    }

    public Limit createLimit(Long accountId, Double amount, boolean active) {
        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Рахунок не знайдено"));

        if (active) {
            limitRepository.findByAccountIdAndActiveTrue(accountId).ifPresent(oldLimit -> {
                oldLimit.setActive(false);
                limitRepository.save(oldLimit);
            });
        }

        Limit limit = new Limit();
        limit.setAccount(account);
        limit.setDailyLimitAmount(amount);
        limit.setActive(active);

        return limitRepository.save(limit);
    }

    public Limit updateLimit(Long id, Double amount, boolean active) {
        Limit existing = getById(id);

        existing.setDailyLimitAmount(amount);
        existing.setActive(active);

        return limitRepository.save(existing);
    }

    public void deleteLimit(Long id) {
        if (!limitRepository.existsById(id)) {
            throw new RuntimeException("Неможливо видалити: Ліміт з ID " + id + " не знайдено");
        }
        limitRepository.deleteById(id);
    }
}