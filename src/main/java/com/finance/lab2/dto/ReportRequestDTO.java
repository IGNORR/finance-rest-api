package com.finance.lab2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ReportRequestDTO {
    @NotNull(message = "ID рахунку обов'язкове")
    private Long accountId;

    @NotBlank(message = "Вкажіть тип звіту (наприклад, MONTHLY)")
    private String reportType;

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }
    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }
}