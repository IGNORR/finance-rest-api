package com.lab4.account_service.dto;

import lombok.Data;

@Data
public class LimitResponseDTO {
    private Long id;
    private Long accountId;
    private Double dailyLimitAmount;
    private boolean active;
}