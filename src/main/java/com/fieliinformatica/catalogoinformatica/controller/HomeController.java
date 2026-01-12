package com.fieliinformatica.catalogoinformatica.controller;

import com.fieliinformatica.catalogoinformatica.model.Produto;
import com.fieliinformatica.catalogoinformatica.service.ProdutoService;
import com.fieliinformatica.catalogoinformatica.service.ServicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/")
public class HomeController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private ServicoService servicoService;

    @GetMapping
    public String home(Model model) {

        List<Produto> produtos = produtoService.findAll();
        produtos.forEach(produtoService::encodeImage);

        model.addAttribute("produtos", produtos);
        model.addAttribute("servicos", servicoService.listarAtivos());

        return "index";
    }
}
