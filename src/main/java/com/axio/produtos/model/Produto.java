package com.axio.produtos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Mapeia uma tabela (Hibernate)
@Entity
public class Produto {

    // Indica qual atributo será a chave primária da tabela.
    @Id
    // Indica que o identificador será gerado automaticamente.
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    // Atributos
    private Long id;
    private String nome;
    private double preco;
    private Integer quantidade;

    // Construtor vazio
    public Produto() {}

    // Construtor com parametros
    public Produto(String nome, double preco, Integer quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    } 
}
