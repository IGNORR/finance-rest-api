package com.lab4.account_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyResponseDTO {
    private Long id;
    private String code;
    private String name;
    private Double exchangeRate;
}