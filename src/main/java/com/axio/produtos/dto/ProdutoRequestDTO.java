package com.axio.produtos.dto;


public record ProdutoRequestDTO(
    String nome,
    double preco,
    Integer quantidade
) {
}
