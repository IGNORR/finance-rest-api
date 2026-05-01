package com.lab4.transaction_service.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TransactionResponseDTO {
    private Long id;
    private Long fromAccountId;
    private Long toAccountId;
    private Double amount;
    private Double receivedAmount;
    private String status;
    private LocalDateTime timestamp;
}