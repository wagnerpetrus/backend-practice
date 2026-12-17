package com.axio.produtos.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.axio.produtos.dto.categoria.CategoriaRequestDTO;
import com.axio.produtos.dto.categoria.CategoriaResponseDTO;
import com.axio.produtos.model.Categoria;
import com.axio.produtos.repository.CategoriaRepository;

@Service
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    // CONVERTER ENTITY ORIGINAL PARA RESPONSE
    private CategoriaResponseDTO converterParaResponse(Categoria categoria) {
        return new CategoriaResponseDTO(
            categoria.getId(),
            categoria.getNome(),
            categoria.getDescricao()
        );
    }

    // CADASTRAR CATEGORIA
    public CategoriaResponseDTO cadastrar(CategoriaRequestDTO dados) {
        validarNome(dados.nome());
        if (categoriaRepository.existsByNomeIgnoreCase(dados.nome())) {
            throw new IllegalArgumentException("Nome já existente");
        }

        Categoria categoria = new Categoria(
            dados.nome(),
            dados.descricao()
        );

        Categoria categoriaSalva = categoriaRepository.save(categoria);

        return converterParaResponse(categoriaSalva);
    }

    // LISTAR CATEGORIAS
    public List<CategoriaResponseDTO> listar() {
        List<Categoria> categorias = categoriaRepository.findAll();
        List<CategoriaResponseDTO> resposta = new ArrayList<>();

        for (Categoria categoria : categorias) {
            resposta.add(converterParaResponse(categoria));
        }

        return resposta;
    }

    public List<CategoriaResponseDTO> buscarPorNome(String nome) {
        validarNome(nome);
        List<Categoria> categorias = categoriaRepository.findByNomeContainingIgnoreCase(nome);
        List<CategoriaResponseDTO> resposta = new ArrayList<>();

        for (Categoria categoria : categorias) {
            resposta.add(converterParaResponse(categoria));
        }

        return resposta;
    }

    private void validarNome(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }
    }
}
