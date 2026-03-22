package com.finance.lab2.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserRequestDTO {
    @NotBlank(message = "Ім'я не може бути порожнім")
    private String name;

    @Email(message = "Некоректний формат email")
    @NotBlank(message = "Email обов'язковий")
    private String email;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}