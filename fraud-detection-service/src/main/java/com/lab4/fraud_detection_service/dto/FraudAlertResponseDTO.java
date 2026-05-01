package com.lab4.fraud_detection_service.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class FraudAlertResponseDTO {
    private Long id;
    private Long fromAccountId;
    private Long toAccountId;
    private Double amount;
    private String reason;
    private LocalDateTime detectedAt;
}