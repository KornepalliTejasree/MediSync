package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.PharmacyRequest;
import java.util.List;

public interface PharmacyRepository extends JpaRepository<PharmacyRequest, Long> {
    // Fetch only upcoming requests (PENDING or PROCESSING)
    List<PharmacyRequest> findByStatusIn(List<String> statuses);
}