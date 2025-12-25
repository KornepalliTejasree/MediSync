package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.model.Laboratory;

public interface LaboratoryRepository extends JpaRepository<Laboratory, Long> {
}