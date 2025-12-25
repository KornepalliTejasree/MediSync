package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.AmbulanceRequest;

public interface AmbulanceRepository extends JpaRepository<AmbulanceRequest, Long> {
}