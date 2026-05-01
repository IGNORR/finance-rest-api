package com.lab4.transaction_service.repository;

import com.lab4.transaction_service.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByFromAccountIdOrToAccountId(Long fromId, Long toId);

    long countByFromAccountIdAndTimestampAfter(Long fromAccountId, LocalDateTime since);
}