package com.lab4.transaction_service.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransactionRequestDTO {

    @NotNull(message = "Рахунок відправника обов'язковий")
    private Long fromAccountId;

    @NotNull(message = "Рахунок отримувача обов'язковий")
    private Long toAccountId;

    @NotNull(message = "Сума обов'язкова")
    @Positive(message = "Сума має бути більшою за нуль")
    private Double amount;
}