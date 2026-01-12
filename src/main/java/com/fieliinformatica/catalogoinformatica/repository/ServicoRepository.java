package com.fieliinformatica.catalogoinformatica.repository;

import com.fieliinformatica.catalogoinformatica.model.Servico;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServicoRepository extends JpaRepository<Servico, Long> {
    List<Servico> findByAtivoTrue();
}
