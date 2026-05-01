package com.lab4.fraud_detection_service.dto;

import lombok.Data;

@Data
public class FraudCheckRequest {
    private Long fromAccountId;
    private Long toAccountId;
    private Double amount;
}