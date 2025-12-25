package com.example.demo.controller;

import com.example.demo.service.PatientService;
import com.example.demo.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardDataController {

    @Autowired
    private PatientService patientService;

    @Autowired
    private AppointmentService appointmentService;

    @GetMapping("/stats")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        // These methods should exist in your Service classes
        stats.put("totalPatients", patientService.getAllPatients().size());
        stats.put("totalAppointments", appointmentService.getAllAppointments().size());
        stats.put("doctorsOnDuty", 24); // You can link DoctorService here later
        return stats;
    }
}