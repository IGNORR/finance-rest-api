package com.finance.lab2.controller;

import com.finance.lab2.dto.ReportResponseDTO;
import com.finance.lab2.dto.UserReportDTO;
import com.finance.lab2.service.ReportService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/user/{userId}")
    public UserReportDTO getUserReport(@PathVariable Long userId) {
        return reportService.generateUserGeneralReport(userId);
    }

    // Ендпоінт для отримання звіту: GET http://localhost:8080/api/reports/account/1
    @GetMapping("/account/{accountId}")
    public ReportResponseDTO getAccountReport(@PathVariable Long accountId) {
        return reportService.generateAccountReport(accountId);
    }
}