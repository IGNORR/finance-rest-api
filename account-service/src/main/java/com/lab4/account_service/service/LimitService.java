package com.lab4.account_service.service;

import com.lab4.account_service.model.Account;
import com.lab4.account_service.model.Limit;
import com.lab4.account_service.repository.AccountRepository;
import com.lab4.account_service.repository.LimitRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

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

    public Optional<Limit> findByAccountIdAndActiveTrue(Long accountId) {
        return limitRepository.findByAccountIdAndActiveTrue(accountId);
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
            throw new RuntimeException("Ліміт з ID " + id + " не знайдено");
        }
        limitRepository.deleteById(id);
    }
}