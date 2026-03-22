package com.finance.lab2.repository;

import com.finance.lab2.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Пошук усіх транзакцій конкретного рахунку (і як відправника, і як отримувача)
    List<Transaction> findByFromAccountIdOrToAccountId(Long fromId, Long toId);
}