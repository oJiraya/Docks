package com.example.lista.repository;

import com.example.lista.model.Nome;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NomeRepository extends JpaRepository<Nome, Long> {

    List<Nome> findByNome(String nome);

    void deleteByNome(String nome);
}
