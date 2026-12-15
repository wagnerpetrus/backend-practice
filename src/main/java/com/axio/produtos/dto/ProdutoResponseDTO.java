package com.axio.produtos.dto;

public record ProdutoResponseDTO(
    Long id,
    String nome,
    double preco,
    Integer quantidade
) {
}
