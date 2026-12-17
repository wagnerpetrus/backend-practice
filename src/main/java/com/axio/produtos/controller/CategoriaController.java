package com.axio.produtos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.axio.produtos.dto.categoria.CategoriaRequestDTO;
import com.axio.produtos.dto.categoria.CategoriaResponseDTO;
import com.axio.produtos.service.CategoriaService;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {
    private final CategoriaService categoriaService;
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    // REQUISICAO HTTP POST
    @PostMapping
    public CategoriaResponseDTO cadastrar(@RequestBody CategoriaRequestDTO dados) {
        return categoriaService.cadastrar(dados);
    }

    // REQUISICAO HTTP GET
    @GetMapping
    public List<CategoriaResponseDTO> listar() {
        return categoriaService.listar();
    }

    @GetMapping("/{nome}")
    public List<CategoriaResponseDTO> buscarPorNome(@PathVariable String nome) {
        return categoriaService.buscarPorNome(nome);
    }
}
