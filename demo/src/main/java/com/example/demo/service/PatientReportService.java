package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.model.PatientReport;
import com.example.demo.repository.PatientReportRepository;

import java.util.List;

@Service
public class PatientReportService {

    private final PatientReportRepository repository;

    public PatientReportService(PatientReportRepository repository) {
        this.repository = repository;
    }

    public PatientReport saveReport(PatientReport report) {
        return repository.save(report);
    }

    public List<PatientReport> getReportsByPatient(Long patientId) {
        return repository.findByPatientId(patientId);
    }

    public List<PatientReport> getAllReports() {
        return repository.findAll();
    }
}