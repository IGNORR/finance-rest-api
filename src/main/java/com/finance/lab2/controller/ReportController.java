package com.finance.lab2.controller;

import com.finance.lab2.dto.ReportResponseDTO;
import com.finance.lab2.dto.UserReportDTO;
import com.finance.lab2.service.ReportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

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

    @GetMapping("/account/{accountId}")
    public ReportResponseDTO getAccountReport(
            @PathVariable Long accountId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        return reportService.generateAccountReport(accountId, startDate, endDate);
    }
}