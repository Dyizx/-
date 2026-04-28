package com.example.stationery.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.example.stationery.dto.AccountDTO;
import com.example.stationery.model.Account;
import com.example.stationery.service.AccountService;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService service;

    @PostMapping
    public Account create(@RequestBody @Valid AccountDTO dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public Account update(@PathVariable Long id,
                          @RequestBody @Valid AccountDTO dto) {
        return service.update(id, dto);
    }
}
