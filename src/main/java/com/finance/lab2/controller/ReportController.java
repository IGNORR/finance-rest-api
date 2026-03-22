package com.finance.lab2.controller;

import com.finance.lab2.dto.ReportRequestDTO;
import com.finance.lab2.dto.ReportResponseDTO;
import com.finance.lab2.model.Report;
import com.finance.lab2.service.ReportService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping
    public List<ReportResponseDTO> getAll() {
        return reportService.getAllReports().stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReportResponseDTO> getById(@PathVariable Long id) {
        return reportService.getReportById(id).map(r -> ResponseEntity.ok(mapToDTO(r))).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ReportResponseDTO create(@Valid @RequestBody ReportRequestDTO dto) {
        Report report = new Report();
        report.setAccountId(dto.getAccountId());
        report.setReportType(dto.getReportType());
        return mapToDTO(reportService.createReport(report));
    }

    private ReportResponseDTO mapToDTO(Report report) {
        ReportResponseDTO dto = new ReportResponseDTO();
        dto.setId(report.getId());
        dto.setAccountId(report.getAccountId());
        dto.setReportType(report.getReportType());
        dto.setGeneratedAt(report.getGeneratedAt());
        return dto;
    }
}