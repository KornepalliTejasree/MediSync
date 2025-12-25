package com.example.demo.service;

import com.example.demo.model.Report;
import com.example.demo.repository.ReportRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReportService {

    private final ReportRepository repository;

    public ReportService(ReportRepository repository) {
        this.repository = repository;
    }

    public List<Report> getAllReports() {
        return repository.findAll();
    }

    public Optional<Report> getReportById(Long id) {
        return repository.findById(id);
    }

    public List<Report> getReportsByPatientId(Long patientId) {
        return repository.findByPatientId(patientId);
    }

    public Report saveReport(Report report) {
        return repository.save(report);
    }

    public void deleteReport(Long id) {
        repository.deleteById(id);
    }
}