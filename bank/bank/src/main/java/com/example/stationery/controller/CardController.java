package com.example.stationery.controller;

import com.example.stationery.dto.CardDTO;
import com.example.stationery.model.Card;
import com.example.stationery.service.CardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @PostMapping
    public Card create(@Valid @RequestBody CardDTO dto) {
        return cardService.create(dto);
    }

    @PutMapping("/{id}")
    public Card update(@PathVariable Long id, @Valid @RequestBody CardDTO dto) {
        return cardService.update(id, dto);
    }

    @GetMapping
    public List<Card> getAll() {
        return cardService.getAll();
    }
}
