package com.lab4.fraud_detection_service.repository;

import com.lab4.fraud_detection_service.model.FraudAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FraudAlertRepository extends JpaRepository<FraudAlert, Long> {
    List<FraudAlert> findByFromAccountId(Long fromAccountId);
}