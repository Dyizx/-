package com.example.stationery.controller;

import com.example.stationery.dto.CardDTO;
import com.example.stationery.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/web/cards")
@RequiredArgsConstructor
public class CardWebController {

    private final CardService cardService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("title", "Cards");
        model.addAttribute("cards", cardService.getAll());
        return "card/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("title", "Create Card");
        model.addAttribute("card", new CardDTO());
        model.addAttribute("action", "/web/cards");
        return "card/form";
    }

    @PostMapping
    public String create(@ModelAttribute("card") CardDTO dto) {
        cardService.create(dto);
        return "redirect:/web/cards";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        CardDTO dto = cardService.findDtoById(id);

        model.addAttribute("title", "Edit Card");
        model.addAttribute("card", dto);
        model.addAttribute("action", "/web/cards/edit/" + id);
        return "card/form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("card") CardDTO dto) {
        cardService.update(id, dto);
        return "redirect:/web/cards";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        cardService.delete(id);
        return "redirect:/web/cards";
    }
}