package com.example.lista.service;

import com.example.lista.model.Nome;
import com.example.lista.repository.NomeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NomeService {

    private final NomeRepository repository;

    public NomeService(NomeRepository repository) {
        this.repository = repository;
    }

    public Nome salvar(String nome) {
        return repository.save(new Nome(nome));
    }

    public void atualizarTodos(String nomeAntigo, String nomeNovo) {
        List<Nome> nomes = repository.findByNome(nomeAntigo);
        nomes.forEach(n -> n.setNome(nomeNovo));
        repository.saveAll(nomes);
    }

    public void deletarTodos(String nome) {
        repository.deleteByNome(nome);
    }

    public List<Nome> listar() {
        return repository.findAll();
    }
}
