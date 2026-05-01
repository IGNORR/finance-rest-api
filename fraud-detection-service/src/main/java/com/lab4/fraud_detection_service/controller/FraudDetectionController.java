package com.lab4.fraud_detection_service.controller;

import com.lab4.fraud_detection_service.dto.FraudAlertResponseDTO;
import com.lab4.fraud_detection_service.dto.FraudCheckRequest;
import com.lab4.fraud_detection_service.model.FraudAlert;
import com.lab4.fraud_detection_service.service.FraudDetectionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/fraud")
public class FraudDetectionController {

    private final FraudDetectionService fraudDetectionService;

    public FraudDetectionController(FraudDetectionService fraudDetectionService) {
        this.fraudDetectionService = fraudDetectionService;
    }

    @PostMapping("/check")
    public boolean checkFraud(@RequestBody FraudCheckRequest request) {
        return fraudDetectionService.checkFraud(request);
    }

    @GetMapping("/alerts")
    public List<FraudAlertResponseDTO> getAllAlerts() {
        return fraudDetectionService.getAllAlerts().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/alerts/account/{accountId}")
    public List<FraudAlertResponseDTO> getByAccount(@PathVariable Long accountId) {
        return fraudDetectionService.getAlertsByAccount(accountId).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    private FraudAlertResponseDTO mapToDTO(FraudAlert alert) {
        FraudAlertResponseDTO dto = new FraudAlertResponseDTO();
        dto.setId(alert.getId());
        dto.setFromAccountId(alert.getFromAccountId());
        dto.setToAccountId(alert.getToAccountId());
        dto.setAmount(alert.getAmount());
        dto.setReason(alert.getReason());
        dto.setDetectedAt(alert.getDetectedAt());
        return dto;
    }
}