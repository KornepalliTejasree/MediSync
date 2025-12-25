package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.PharmacyRequest;
import com.example.demo.service.PharmacyService;
import java.util.List;

@RestController
@RequestMapping("/api/pharmacy")
@CrossOrigin("*")
public class PharmacyController {

    private final PharmacyService service;

    public PharmacyController(PharmacyService service) {
        this.service = service;
    }

    // Create a new pharmacy request
    @PostMapping("/request")
    public ResponseEntity<PharmacyRequest> createRequest(@RequestBody PharmacyRequest request) {
        PharmacyRequest created = service.createRequest(request);
        return ResponseEntity.ok(created);
    }

    // Get all upcoming requests
    @GetMapping("/upcoming")
    public ResponseEntity<List<PharmacyRequest>> getUpcomingRequests() {
        List<PharmacyRequest> upcoming = service.getUpcomingRequests();
        return ResponseEntity.ok(upcoming);
    }

    // Update status
    @PutMapping("/{id}/status")
    public ResponseEntity<PharmacyRequest> updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        try {
            PharmacyRequest updated = service.updateStatus(id, status);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}