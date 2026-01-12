package com.fieliinformatica.catalogoinformatica.service;

import com.fieliinformatica.catalogoinformatica.model.Produto;
import com.fieliinformatica.catalogoinformatica.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto save(Produto produto) {
        return produtoRepository.save(produto);
    }

    public Produto findByNome(String nome) {
        return produtoRepository.findByNome(nome);
    }

    public void delete(Produto produto) {
        produtoRepository.delete(produto);
    }


    public List<Produto> findAll() {
        return produtoRepository.findAll();
    }
    public Produto findById(Long id) {
        return produtoRepository.findById(id).orElseThrow();
    }

    public void deleteById(Long id) {
        produtoRepository.deleteById(id);
    }

    public void encodeImage(Produto produto) {
        if (produto.getImagem() != null && produto.getImagem().length > 0) {
            produto.setImagemBase64(
                    Base64.getEncoder().encodeToString(produto.getImagem())
            );
        }
    }
}
