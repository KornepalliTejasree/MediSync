package com.example.demo.controller;

import com.example.demo.model.Bed;
import com.example.demo.service.BedService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/beds")
@CrossOrigin("*")
public class BedController {

    private final BedService bedService;

    public BedController(BedService bedService) {
        this.bedService = bedService;
    }

    @GetMapping("/ward/{wardId}")
    public List<Bed> getBedsByWard(@PathVariable Long wardId) {
        return bedService.getBedsByWard(wardId);
    }

    @PostMapping
    public Bed createBed(@RequestBody Bed bed) {
        return bedService.saveBed(bed);
    }

    @DeleteMapping("/{id}")
    public void deleteBed(@PathVariable Long id) {
        bedService.deleteBed(id);
    }
}