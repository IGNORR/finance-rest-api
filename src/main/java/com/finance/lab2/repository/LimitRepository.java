package com.finance.lab2.repository;

import com.finance.lab2.model.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LimitRepository extends JpaRepository<Limit, Long> {
    // Можна буде шукати ліміт для конкретного рахунку
    Optional<Limit> findByAccountIdAndActiveTrue(Long accountId);
}