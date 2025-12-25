package com.example.demo.controller;

import com.example.demo.model.Ward;
import com.example.demo.service.WardService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/wards")
@CrossOrigin("*")
public class WardController {

    private final WardService wardService;

    public WardController(WardService wardService) {
        this.wardService = wardService;
    }

    @GetMapping
    public List<Ward> getAllWards() {
        return wardService.getAllWards();
    }

    @PostMapping
    public Ward createWard(@RequestBody Ward ward) {
        return wardService.saveWard(ward);
    }

    @GetMapping("/{id}")
    public Ward getWard(@PathVariable Long id) {
        return wardService.getWardById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteWard(@PathVariable Long id) {
        wardService.deleteWard(id);
    }
}