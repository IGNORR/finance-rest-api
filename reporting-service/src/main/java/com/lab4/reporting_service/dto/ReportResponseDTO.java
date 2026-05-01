package com.lab4.reporting_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReportResponseDTO {
    private Long accountId;
    private Double totalInflow;
    private Double totalOutflow;
    private Double currentBalance;
    private LocalDateTime generatedAt;
    private List<ReportTransactionDTO> transactions;
}