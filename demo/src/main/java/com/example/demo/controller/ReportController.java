package com.example.demo.controller;

import com.example.demo.model.Report;
import com.example.demo.service.ReportService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class ReportController {

    private final ReportService service;

    public ReportController(ReportService service) {
        this.service = service;
    }

    @GetMapping
    public List<Report> getAllReports() {
        return service.getAllReports();
    }

    @GetMapping("/{id}")
    public Optional<Report> getReportById(@PathVariable Long id) {
        return service.getReportById(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<Report> getReportsByPatientId(@PathVariable Long patientId) {
        return service.getReportsByPatientId(patientId);
    }

    @PostMapping
    public Report createReport(@RequestBody Report report) {
        // Ensure the patient object exists
        if (report.getPatient() == null || report.getPatient().getId() == null) {
            throw new RuntimeException("Patient ID is required");
        }
        return service.saveReport(report);
    }

    @DeleteMapping("/{id}")
    public void deleteReport(@PathVariable Long id) {
        service.deleteReport(id);
    }
}