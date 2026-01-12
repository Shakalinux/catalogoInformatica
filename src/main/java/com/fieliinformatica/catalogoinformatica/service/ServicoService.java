package com.fieliinformatica.catalogoinformatica.service;

import com.fieliinformatica.catalogoinformatica.model.Servico;
import com.fieliinformatica.catalogoinformatica.repository.ServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {

   @Autowired
   private ServicoRepository servicoRepository;

    public ServicoService(ServicoRepository servicoRepository) {
        this.servicoRepository = servicoRepository;
    }

    public Servico save(Servico servico) {
        return servicoRepository.save(servico);
    }


    public void deleteById(Long id) {
        servicoRepository.deleteById(id);
    }

    public List<Servico> listarAtivos() {
        return servicoRepository.findByAtivoTrue();
    }

    public Servico salvar(Servico servico) {
        return servicoRepository.save(servico);
    }

    public Servico buscarPorId(Long id) {
        return servicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado"));
    }

    public void desativar(Long id) {
        Servico servico = buscarPorId(id);
        servico.setAtivo(false);
        servicoRepository.save(servico);
    }

    public List<Servico> findAll() {
        return servicoRepository.findAll();
    }
}
