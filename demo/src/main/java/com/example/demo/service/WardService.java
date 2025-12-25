package com.example.demo.service;

import com.example.demo.model.Ward;
import com.example.demo.repository.WardRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class WardService {

    private final WardRepository wardRepository;

    public WardService(WardRepository wardRepository) {
        this.wardRepository = wardRepository;
    }

    public List<Ward> getAllWards() {
        return wardRepository.findAll();
    }

    public Ward saveWard(Ward ward) {
        return wardRepository.save(ward);
    }

    public Ward getWardById(Long id) {
        return wardRepository.findById(id).orElse(null);
    }

    public void deleteWard(Long id) {
        wardRepository.deleteById(id);
    }
}