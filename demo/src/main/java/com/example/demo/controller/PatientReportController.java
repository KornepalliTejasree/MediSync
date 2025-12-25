package com.example.demo.controller;

import org.springframework.web.bind.annotation.*;
import com.example.demo.model.PatientReport;
import com.example.demo.service.PatientReportService;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin("*")
public class PatientReportController {

    private final PatientReportService service;

    public PatientReportController(PatientReportService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public PatientReport addReport(@RequestBody PatientReport report) {
        return service.saveReport(report);
    }

    @GetMapping("/patient/{id}")
    public List<PatientReport> getReportsByPatient(@PathVariable Long id) {
        return service.getReportsByPatient(id);
    }

    @GetMapping("/all")
    public List<PatientReport> getAllReports() {
        return service.getAllReports();
    }
}