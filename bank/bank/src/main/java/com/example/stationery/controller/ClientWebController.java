package com.example.stationery.controller;

import com.example.stationery.dto.ClientDTO;
import com.example.stationery.service.ClientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/web/clients")
@RequiredArgsConstructor
public class ClientWebController {

    private final ClientService clientService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("title", "Clients");
        model.addAttribute("clients", clientService.getAll());
        return "client/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("title", "Create Client");
        model.addAttribute("client", new ClientDTO());
        model.addAttribute("action", "/web/clients");
        return "client/form";
    }

    @PostMapping
    public String create(@ModelAttribute("client") ClientDTO dto) {
        clientService.create(dto);
        return "redirect:/web/clients";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        ClientDTO dto = clientService.findDtoById(id);

        model.addAttribute("title", "Edit Client");
        model.addAttribute("client", dto);
        model.addAttribute("action", "/web/clients/edit/" + id);
        return "client/form";
    }

    @PostMapping("/edit/{id}")
    public String update(@PathVariable Long id, @ModelAttribute("client") ClientDTO dto) {
        clientService.update(id, dto);
        return "redirect:/web/clients";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        clientService.delete(id);
        return "redirect:/web/clients";
    }
}