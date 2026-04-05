package com.finance.lab2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class ReportTransactionDTO {
    private Long transactionId;
    private LocalDateTime date;
    private String type;
    private String counterpartyAccount;
    private Double amount;
}