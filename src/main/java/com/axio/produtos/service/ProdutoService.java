package com.axio.produtos.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.axio.produtos.dto.produto.ProdutoRequestDTO;
import com.axio.produtos.dto.produto.ProdutoResponseDTO;
import com.axio.produtos.model.Produto;
import com.axio.produtos.repository.ProdutoRepository;

@Service
public class ProdutoService {

    // Injeção de dependencia (DI)
    private final ProdutoRepository produtoRepository;

    // Construtor passando o repository
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    private ProdutoResponseDTO converterParaResponse(Produto produto){
        return new ProdutoResponseDTO(
            produto.getId(),
            produto.getNome(),
            produto.getPreco(),
            produto.getQuantidade()
        );
    }

    // Cadastra produto (RequestDTO -> Entity -> ResponseDTO)
    public ProdutoResponseDTO cadastrar(ProdutoRequestDTO dados){

        validarProduto(dados);

        // Entity Produto
        Produto produto = new Produto(
            dados.nome(),
            dados.preco(),
            dados.quantidade()
        );

        Produto produtoSalvo = produtoRepository.save(produto);

        return converterParaResponse(produtoSalvo);
    }

    public List<ProdutoResponseDTO> listar() {
        List<Produto> produtos = produtoRepository.findAll();
        List<ProdutoResponseDTO> resposta = new ArrayList<>();

        for (Produto produto : produtos) {
            resposta.add(converterParaResponse(produto));
        }

        return resposta;
    }

    public ProdutoResponseDTO buscarPorId(Long id) {

        validarId(id);

        Produto produto = produtoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(
            HttpStatus.NOT_FOUND,
            "Produto não encontrado"
        ));

        return converterParaResponse(produto);
    }

    // FUNCOES PRIVADAS
    private void validarProduto(ProdutoRequestDTO dados) {

        if (dados.nome() == null || dados.nome().isBlank()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        
        if (dados.preco() <= 0) {
            throw new IllegalArgumentException("Preço deve ser maior que zero");
        }

        if (dados.quantidade() == null || dados.quantidade() < 0) {
            throw new IllegalArgumentException("Quantidade inválida");
        }
    }

    private void validarId(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("Id inválido");
        }
    }
}
