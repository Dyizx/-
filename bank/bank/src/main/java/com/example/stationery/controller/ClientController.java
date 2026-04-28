package com.example.stationery.controller;

import com.example.stationery.dto.ClientDTO;
import com.example.stationery.model.Client;
import com.example.stationery.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    public Client create(@Valid @RequestBody ClientDTO dto) {
        return clientService.create(dto);
    }

    @PutMapping("/{id}")
    public Client update(@PathVariable Long id, @Valid @RequestBody ClientDTO dto) {
        return clientService.update(id, dto);
    }

    @GetMapping
    public List<Client> getAll() {
        return clientService.getAll();
    }
}
