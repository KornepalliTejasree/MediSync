package com.example.demo.service;

import com.example.demo.model.Bed;
import com.example.demo.repository.BedRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BedService {

    private final BedRepository bedRepository;

    public BedService(BedRepository bedRepository) {
        this.bedRepository = bedRepository;
    }

    public List<Bed> getBedsByWard(Long wardId) {
        return bedRepository.findByWard_WardId(wardId);
    }

    public Bed saveBed(Bed bed) {
        return bedRepository.save(bed);
    }

    public void deleteBed(Long id) {
        bedRepository.deleteById(id);
    }
}