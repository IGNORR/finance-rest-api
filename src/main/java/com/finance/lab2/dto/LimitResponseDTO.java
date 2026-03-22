package com.finance.lab2.dto;

import lombok.Data;

@Data
public class LimitResponseDTO {
    private Long id;
    private Long accountId;
    private Double dailyLimitAmount;
    private boolean active;
}