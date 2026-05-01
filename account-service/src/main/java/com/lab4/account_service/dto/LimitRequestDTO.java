package com.lab4.account_service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class LimitRequestDTO {
    @NotNull(message = "ID рахунку не може бути порожнім")
    private Long accountId;

    @Positive(message = "Ліміт має бути більшим за нуль!")
    private Double dailyLimitAmount;

    private boolean active;
}