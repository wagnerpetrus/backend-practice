package com.axio.produtos.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.axio.produtos.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
    List<Categoria> findByNomeContainingIgnoreCase(String nome);
    boolean existsByNomeIgnoreCase(String nome);
}
