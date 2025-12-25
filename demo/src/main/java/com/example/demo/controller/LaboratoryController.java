package com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Laboratory;
import com.example.demo.service.LaboratoryService;

@RestController
@RequestMapping("/api/laboratory")
@CrossOrigin(origins = "*")
public class LaboratoryController {

    private final LaboratoryService service;

    public LaboratoryController(LaboratoryService service) {
        this.service = service;
    }

    @PostMapping
    public Laboratory createTest(@RequestBody Laboratory lab) {
        return service.saveTest(lab);
    }

    @GetMapping
    public List<Laboratory> getTests() {
        return service.getAllTests();
    }

    @DeleteMapping("/{id}")
    public void deleteTest(@PathVariable Long id) {
        service.deleteTest(id);
    }
}