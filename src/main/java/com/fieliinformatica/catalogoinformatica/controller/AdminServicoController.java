package com.fieliinformatica.catalogoinformatica.controller;

import com.fieliinformatica.catalogoinformatica.model.Servico;
import com.fieliinformatica.catalogoinformatica.service.ServicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/servicos")
public class AdminServicoController {

    @Autowired
    private ServicoService servicoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("title", "Gerenciar Serviços");
        model.addAttribute("servicos", servicoService.findAll());
        model.addAttribute("servico", new Servico());
        model.addAttribute("content", "admin/servico/list");
        return "admin/layout";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Servico servico) {
        servicoService.save(servico);
        return "redirect:/admin/servicos";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        servicoService.deleteById(id);
        return "redirect:/admin/servicos";
    }
}
