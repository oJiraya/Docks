package com.example.lista.controller;

import com.example.lista.model.Nome;
import com.example.lista.service.NomeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/nomes")
public class NomeController {

    private final NomeService service;

    public NomeController(NomeService service) {
        this.service = service;
    }

    @PostMapping
    public Nome inserir(@RequestParam String nome) {
        return service.salvar(nome);
    }

    @PutMapping
    public void atualizar(
            @RequestParam String nomeAntigo,
            @RequestParam String nomeNovo
    ) {
        service.atualizarTodos(nomeAntigo, nomeNovo);
    }

    @DeleteMapping
    public void deletar(@RequestParam String nome) {
        service.deletarTodos(nome);
    }

    @GetMapping
    public List<Nome> listar() {
        return service.listar();
    }
}
