package com.finance.lab2.dto;

import lombok.Data;

@Data
public class AccountResponseDTO {
    private Long id;
    private String accountNumber;
    private Double balance;
    private String currency; // Тут ми повернемо код валюти, наприклад "UAH"
    private Long userId;     // ID власника
}