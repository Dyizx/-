package com.example.stationery.controller;

import com.example.stationery.dto.TransactionDTO;
import com.example.stationery.model.Transaction;
import com.example.stationery.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService service;

    @PostMapping
    public Transaction create(@RequestBody @Valid TransactionDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Transaction update(@PathVariable Long id,
                              @RequestBody @Valid TransactionDTO dto) {
        return service.update(id, dto);
    }

    @GetMapping
    public List<Transaction> getAll() {
        return service.getAll();
    }

    @PostMapping("/transfer")
    public Transaction transfer(@RequestBody @Valid TransactionDTO dto) {
        return service.transfer(dto);
    }
}
