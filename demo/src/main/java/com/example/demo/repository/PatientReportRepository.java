package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.PatientReport;
import java.util.List;

public interface PatientReportRepository extends JpaRepository<PatientReport, Long> {
    List<PatientReport> findByPatientId(Long patientId);
}