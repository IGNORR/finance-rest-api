package com.finance.lab2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponseDTO {
    private Long accountId;
    private String accountNumber;
    private Double totalInflow;      // Всього зайшло
    private Double totalOutflow;     // Всього пішло
    private Double currentBalance;   // Поточний залишок
    private LocalDateTime generatedAt; // Коли створено звіт
}