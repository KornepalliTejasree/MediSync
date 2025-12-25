package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.model.AmbulanceRequest;
import com.example.demo.repository.AmbulanceRepository;

@Service
public class AmbulanceService {

    private final AmbulanceRepository repository;

    public AmbulanceService(AmbulanceRepository repository) {
        this.repository = repository;
    }

    public AmbulanceRequest requestAmbulance(AmbulanceRequest request) {
        request.setStatus("REQUESTED");
        return repository.save(request);
    }

    public List<AmbulanceRequest> getAllRequests() {
        return repository.findAll();
    }

    public AmbulanceRequest updateStatus(Long id, String status) {
        AmbulanceRequest req = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        req.setStatus(status);
        return repository.save(req);
    }
}