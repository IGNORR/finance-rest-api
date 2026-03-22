package com.finance.lab2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class LimitRequestDTO {
    @NotNull(message = "ID рахунку обов'язкове")
    private Long accountId;

    @Min(value = 1, message = "Денний ліміт має бути більшим за нуль")
    private Double dailyLimitAmount;

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }
    public Double getDailyLimitAmount() { return dailyLimitAmount; }
    public void setDailyLimitAmount(Double dailyLimitAmount) { this.dailyLimitAmount = dailyLimitAmount; }
}