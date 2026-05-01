package com.lab4.account_service.repository;

import com.lab4.account_service.model.Limit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LimitRepository extends JpaRepository<Limit, Long> {
    Optional<Limit> findByAccountIdAndActiveTrue(Long accountId);
}