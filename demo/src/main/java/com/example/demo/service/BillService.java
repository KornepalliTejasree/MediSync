package com.example.demo.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.demo.model.Bill;
import com.example.demo.repository.BillRepository;

@Service
public class BillService {

    private final BillRepository repository;

    public BillService(BillRepository repository) {
        this.repository = repository;
    }

    public Bill saveBill(Bill bill) {
        return repository.save(bill);
    }

    public List<Bill> getAllBills() {
        return repository.findAll();
    }

    public void deleteBill(Long id) {
        repository.deleteById(id);
    }
}