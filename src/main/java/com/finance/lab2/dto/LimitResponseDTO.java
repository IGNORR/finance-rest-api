package com.finance.lab2.dto;

public class LimitResponseDTO {
    private Long id;
    private Long accountId;
    private Double dailyLimitAmount;
    private boolean active;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }

    public Double getDailyLimitAmount() { return dailyLimitAmount; }
    public void setDailyLimitAmount(Double dailyLimitAmount) { this.dailyLimitAmount = dailyLimitAmount; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}