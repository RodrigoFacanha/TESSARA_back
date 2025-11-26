package com.unifor.projeto_tessara.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name= "produtos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String marca;
    private String categoria;

    private int quantidadeEmEstoque = 0;

    private double precoVenda = 10.00;

    public void subtrairEstoque(int qtd) {
        if (this.quantidadeEmEstoque >= qtd) {
            this.quantidadeEmEstoque -= qtd;
        } else {
            throw new RuntimeException("Produto esgotado no momento");
        }
    }
    public void adicionarEstoque(int qtd) {
        this.quantidadeEmEstoque += qtd;
    }
}