package com.finance.lab2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AccountRequestDTO {

    @NotBlank(message = "Номер рахунку не може бути порожнім")
    private String accountNumber;

    @NotNull(message = "Баланс має бути вказаний")
    @PositiveOrZero(message = "Баланс не може бути від'ємним")
    private Double balance;

    @NotBlank(message = "Код валюти обов'язковий")
    @Size(min = 3, max = 3, message = "Код валюти має бути з 3-х літер (напр. USD)")
    private String currency;

    @NotNull(message = "ID користувача обов'язкове")
    private Long userId;
}