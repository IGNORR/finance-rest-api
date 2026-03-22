package com.finance.lab2.repository;

import com.finance.lab2.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    // Автоматично зможемо знаходити всі рахунки конкретного користувача
    List<Account> findByUserId(Long userId);
    boolean existsByAccountNumber(String accountNumber);
}