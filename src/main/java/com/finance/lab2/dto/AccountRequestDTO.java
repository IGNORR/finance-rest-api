package com.finance.lab2.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class AccountRequestDTO {
    @NotBlank(message = "Номер рахунку не може бути порожнім")
    private String accountNumber;

    @Min(value = 0, message = "Баланс не може бути від'ємним")
    private Double balance;

    private String currency;

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
}