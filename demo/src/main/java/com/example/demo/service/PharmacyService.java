package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.model.PharmacyRequest;
import com.example.demo.repository.PharmacyRepository;
import java.util.Arrays;
import java.util.List;

@Service
public class PharmacyService {

    private final PharmacyRepository repository;

    public PharmacyService(PharmacyRepository repository) {
        this.repository = repository;
    }

    // Create a new pharmacy request
    public PharmacyRequest createRequest(PharmacyRequest request) {
        request.setStatus("PENDING");
        return repository.save(request);
    }

    // Get all upcoming requests (PENDING or PROCESSING)
    public List<PharmacyRequest> getUpcomingRequests() {
        return repository.findByStatusIn(Arrays.asList("PENDING", "PROCESSING"));
    }

    // Update status
    public PharmacyRequest updateStatus(Long id, String status) {
        PharmacyRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        request.setStatus(status);
        return repository.save(request);
    }
}