package com.finance.lab2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class TransactionRequestDTO {
    @NotNull(message = "ID рахунку відправника обов'язкове")
    private Long fromAccountId;

    @NotNull(message = "ID рахунку отримувача обов'язкове")
    private Long toAccountId;

    @Min(value = 1, message = "Сума транзакції має бути більшою за нуль")
    private Double amount;

    public Long getFromAccountId() { return fromAccountId; }
    public void setFromAccountId(Long fromAccountId) { this.fromAccountId = fromAccountId; }
    public Long getToAccountId() { return toAccountId; }
    public void setToAccountId(Long toAccountId) { this.toAccountId = toAccountId; }
    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}