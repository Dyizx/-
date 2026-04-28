package com.example.stationery.controller;

import com.example.stationery.dto.AccountDTO;
import com.example.stationery.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/web/accounts")
@RequiredArgsConstructor
public class AccountWebController {

    private final AccountService accountService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("title", "Accounts");
        model.addAttribute("accounts", accountService.findAll());
        return "account/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("title", "Create Account");
        model.addAttribute("account", new AccountDTO());
        model.addAttribute("action", "/web/accounts");
        return "account/form";
    }

    @PostMapping
    public String create(@ModelAttribute("account") AccountDTO dto) {
        accountService.create(dto);
        return "redirect:/web/accounts";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        AccountDTO dto = accountService.findDtoById(id);

        model.addAttribute("title", "Edit Account");
        model.addAttribute("account", dto);
        model.addAttribute("accountId", id);
        model.addAttribute("action", "/web/accounts/edit/" + id);
        return "account/form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("account") AccountDTO dto) {
        accountService.update(id, dto);
        return "redirect:/web/accounts";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        accountService.deleteById(id);
        return "redirect:/web/accounts";
    }
}
