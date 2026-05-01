package com.lab4.reporting_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReportTransactionDTO {
    private Long transactionId;
    private LocalDateTime date;
    private String type;
    private String counterpartyAccountId;
    private Double amount;
}