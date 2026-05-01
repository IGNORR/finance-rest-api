package com.lab4.fraud_detection_service.service;

import com.lab4.fraud_detection_service.dto.FraudCheckRequest;
import com.lab4.fraud_detection_service.model.FraudAlert;
import com.lab4.fraud_detection_service.repository.FraudAlertRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FraudDetectionService {

    private final FraudAlertRepository fraudAlertRepository;

    public FraudDetectionService(FraudAlertRepository fraudAlertRepository) {
        this.fraudAlertRepository = fraudAlertRepository;
    }

    public boolean checkFraud(FraudCheckRequest request) {
        if (request.getAmount() > 10000) {
            saveFraudAlert(request, "Підозріло велика сума: " + request.getAmount());
            return true;
        }

        if (isBlockedPair(request.getFromAccountId(), request.getToAccountId())) {
            saveFraudAlert(request, "Заблокована пара акаунтів");
            return true;
        }

        if (request.getFromAccountId().equals(request.getToAccountId())) {
            saveFraudAlert(request, "Переказ на власний рахунок");
            return true;
        }

        return false;
    }

    public List<FraudAlert> getAllAlerts() {
        return fraudAlertRepository.findAll();
    }

    public List<FraudAlert> getAlertsByAccount(Long accountId) {
        return fraudAlertRepository.findByFromAccountId(accountId);
    }

    private boolean isBlockedPair(Long fromId, Long toId) {
        List<String> blockedPairs = List.of("1-2", "3-5", "4-7");
        return blockedPairs.contains(fromId + "-" + toId);
    }

    private void saveFraudAlert(FraudCheckRequest request, String reason) {
        FraudAlert alert = new FraudAlert();
        alert.setFromAccountId(request.getFromAccountId());
        alert.setToAccountId(request.getToAccountId());
        alert.setAmount(request.getAmount());
        alert.setReason(reason);
        fraudAlertRepository.save(alert);
    }
}