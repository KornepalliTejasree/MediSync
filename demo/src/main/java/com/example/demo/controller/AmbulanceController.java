package com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.AmbulanceRequest;
import com.example.demo.service.AmbulanceService;

@RestController
@RequestMapping("/api/ambulance")
@CrossOrigin("*")
public class AmbulanceController {

    private final AmbulanceService service;

    public AmbulanceController(AmbulanceService service) {
        this.service = service;
    }

    @PostMapping("/request")
    public AmbulanceRequest requestAmbulance(@RequestBody AmbulanceRequest request) {
        return service.requestAmbulance(request);
    }

    @GetMapping
    public List<AmbulanceRequest> getAllRequests() {
        return service.getAllRequests();
    }

    @PutMapping("/{id}/status")
    public AmbulanceRequest updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return service.updateStatus(id, status);
    }
}