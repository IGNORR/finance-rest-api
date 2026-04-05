package com.finance.lab2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReportResponseDTO {
    private Long accountId;
    private String accountNumber;
    private String currency;
    private Double totalInflow;
    private Double totalOutflow;
    private Double currentBalance;
    private LocalDateTime generatedAt;
    private List<ReportTransactionDTO> transactions;
}