package com.axio.produtos.dto.produto;

public record ProdutoResponseDTO(
    Long id,
    String nome,
    double preco,
    Integer quantidade
) {
}
