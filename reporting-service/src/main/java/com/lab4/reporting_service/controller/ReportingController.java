package com.lab4.reporting_service.controller;

import com.lab4.reporting_service.dto.ReportResponseDTO;
import com.lab4.reporting_service.dto.UserReportDTO;
import com.lab4.reporting_service.service.ReportingService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportingController {

    private final ReportingService reportingService;

    public ReportingController(ReportingService reportingService) {
        this.reportingService = reportingService;
    }

    @GetMapping("/account/{accountId}")
    public ReportResponseDTO getAccountReport(@PathVariable Long accountId) {
        return reportingService.generateAccountReport(accountId);
    }

    @GetMapping("/user/{userId}")
    public UserReportDTO getUserReport(@PathVariable Long userId) {
        return reportingService.generateUserReport(userId);
    }
}