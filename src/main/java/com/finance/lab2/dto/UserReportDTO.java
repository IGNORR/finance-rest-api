package com.finance.lab2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserReportDTO {
    private Long userId;
    private int totalAccounts;
    private LocalDateTime generatedAt;
    private Map<String, Double> totalBalancesByCurrency;
    private List<AccountResponseDTO> accounts;
}