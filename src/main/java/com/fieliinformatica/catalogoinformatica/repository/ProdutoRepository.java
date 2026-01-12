package com.fieliinformatica.catalogoinformatica.repository;

import com.fieliinformatica.catalogoinformatica.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    Produto findByNome(String nome);
}
