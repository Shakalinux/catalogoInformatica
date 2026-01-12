package com.fieliinformatica.catalogoinformatica.controller;

import com.fieliinformatica.catalogoinformatica.model.Produto;
import com.fieliinformatica.catalogoinformatica.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin/produtos")
public class AdminProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("title", "Produtos");
        model.addAttribute("active", "produtos");
        var produtos = produtoService.findAll();
        produtos.forEach(produtoService::encodeImage);

        model.addAttribute("produtos", produtoService.findAll());

        model.addAttribute("produto", new Produto());

        model.addAttribute("content", "admin/produtos/list");
        return "admin/layout";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("title", "Novo Produto");
        model.addAttribute("active", "produtos");
        model.addAttribute("produto", new Produto());
        model.addAttribute("content", "admin/produtos/form");
        return "admin/layout";
    }

    @PostMapping("/salvar")
    public String salvar(
            @ModelAttribute Produto produto,
            @RequestParam("file") MultipartFile file
    ) {

        try {
            if (file != null && !file.isEmpty()) {
                produto.setImagem(file.getBytes());
            }
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar imagem", e);
        }

        produtoService.save(produto);
        return "redirect:/admin/produtos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Produto produto = produtoService.findById(id);
        model.addAttribute("title", "Editar Produto");
        model.addAttribute("active", "produtos");
        model.addAttribute("produto", produto);
        model.addAttribute("content", "admin/produtos/form");
        return "admin/layout";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        produtoService.deleteById(id);
        return "redirect:/admin/produtos";
    }
}
