package com.finance.lab2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.Map;

@Data
@AllArgsConstructor
public class UserReportDTO {
    private Long userId;
    private Integer totalAccounts;
    private Map<String, Double> balancesByCurrency;
}