package com.finance.lab2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CurrencyRequestDTO {

    @NotBlank(message = "Код валюти не може бути порожнім")
    @Size(min = 3, max = 3, message = "Код валюти має складатися рівно з 3-х літер (напр. USD)")
    private String code;

    @NotBlank(message = "Назва валюти не може бути порожньою")
    private String name;

    @Positive(message = "Курс валюти має бути більшим за нуль")
    private Double exchangeRate;
}