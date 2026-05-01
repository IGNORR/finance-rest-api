package com.lab4.reporting_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserReportDTO {
    private Long userId;
    private int totalAccounts;
    private LocalDateTime generatedAt;
    private Map<String, Double> totalBalancesByCurrency;
    private List<AccountDTO> accounts;
}