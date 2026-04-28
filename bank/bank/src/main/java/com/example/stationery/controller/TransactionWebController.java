package com.example.stationery.controller;

import com.example.stationery.dto.TransactionDTO;
import com.example.stationery.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/web/transactions")
@RequiredArgsConstructor
public class TransactionWebController {

    private final TransactionService transactionService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("title", "Transactions");
        model.addAttribute("transactions", transactionService.getAll());
        return "transaction/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("title", "Create Transaction");
        model.addAttribute("transaction", new TransactionDTO());
        model.addAttribute("action", "/web/transactions");
        return "transaction/form";
    }

    @PostMapping
    public String create(@ModelAttribute("transaction") TransactionDTO dto) {
        transactionService.create(dto);
        return "redirect:/web/transactions";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        TransactionDTO dto = transactionService.findDtoById(id);

        model.addAttribute("title", "Edit Transaction");
        model.addAttribute("transaction", dto);
        model.addAttribute("action", "/web/transactions/edit/" + id);
        return "transaction/form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("transaction") TransactionDTO dto) {
        transactionService.update(id, dto);
        return "redirect:/web/transactions";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        transactionService.delete(id);
        return "redirect:/web/transactions";
    }
}