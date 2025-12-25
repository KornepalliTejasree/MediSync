package com.example.demo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.demo.model.Bill;
import com.example.demo.service.BillService;

@RestController
@RequestMapping("/api/billing")
@CrossOrigin(origins = "*")
public class BillController {

    private final BillService service;

    public BillController(BillService service) {
        this.service = service;
    }

    @PostMapping
    public Bill createBill(@RequestBody Bill bill) {
        return service.saveBill(bill);
    }

    @GetMapping
    public List<Bill> getBills() {
        return service.getAllBills();
    }

    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable Long id) {
        service.deleteBill(id);
    }
}