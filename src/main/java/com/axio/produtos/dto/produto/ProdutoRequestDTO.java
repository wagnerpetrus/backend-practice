package com.axio.produtos.dto.produto;

public record ProdutoRequestDTO(
    String nome,
    double preco,
    Integer quantidade
) {
}
