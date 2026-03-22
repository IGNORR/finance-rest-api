package com.finance.lab2.service;

import com.finance.lab2.model.Report;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ReportService {
    private final List<Report> reports = new ArrayList<>();
    private Long nextId = 1L;

    public List<Report> getAllReports() { return reports; }

    public Optional<Report> getReportById(Long id) {
        return reports.stream().filter(r -> r.getId().equals(id)).findFirst();
    }

    public Report createReport(Report report) {
        report.setId(nextId++);
        report.setGeneratedAt(LocalDateTime.now().toString()); // Автоматично ставимо час генерації
        reports.add(report);
        return report;
    }
}