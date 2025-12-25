package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.model.Laboratory;
import com.example.demo.repository.LaboratoryRepository;

@Service
public class LaboratoryService {

    private final LaboratoryRepository repository;

    public LaboratoryService(LaboratoryRepository repository) {
        this.repository = repository;
    }

    public Laboratory saveTest(Laboratory lab) {
        return repository.save(lab);
    }

    public List<Laboratory> getAllTests() {
        return repository.findAll();
    }

    public void deleteTest(Long id) {
        repository.deleteById(id);
    }
}