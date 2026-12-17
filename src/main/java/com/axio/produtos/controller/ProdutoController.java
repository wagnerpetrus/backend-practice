package com.axio.produtos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.axio.produtos.dto.produto.ProdutoRequestDTO;
import com.axio.produtos.dto.produto.ProdutoResponseDTO;
import com.axio.produtos.service.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    
    private final ProdutoService produtoService;
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // Requisicao HTTP POST
    @PostMapping
    public ProdutoResponseDTO cadastrar(@RequestBody ProdutoRequestDTO dados) {
        return produtoService.cadastrar(dados);
    }

    // Requisicao HTTP GET
    @GetMapping
    public List<ProdutoResponseDTO> listar() {
        return produtoService.listar();
    }

    // Requisicao HTTP GET com ID sendo passado
    @GetMapping("/{id}")
    public ProdutoResponseDTO buscarPorId(@PathVariable Long id) {
        return produtoService.buscarPorId(id);
    }
}
