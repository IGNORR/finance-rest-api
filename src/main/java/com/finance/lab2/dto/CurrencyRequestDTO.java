package com.finance.lab2.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CurrencyRequestDTO {
    @NotBlank(message = "Код валюти обов'язковий")
    @Size(min = 3, max = 3, message = "Код валюти має містити 3 символи (наприклад, USD)")
    private String code;

    @NotBlank(message = "Назва валюти обов'язкова")
    private String name;

    @DecimalMin(value = "0.0001", message = "Курс має бути більшим за нуль")
    private Double exchangeRate;

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getExchangeRate() { return exchangeRate; }
    public void setExchangeRate(Double exchangeRate) { this.exchangeRate = exchangeRate; }
}