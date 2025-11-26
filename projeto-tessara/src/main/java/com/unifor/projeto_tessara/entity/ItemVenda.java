package com.unifor.projeto_tessara.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "itens_venda")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class ItemVenda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)  // LAZY para otimizar a performance
    @JoinColumn(name = "venda_id", nullable = false)
    private Venda venda;

    @ManyToOne(fetch = FetchType.EAGER) // EAGER para sempre trazer o produto junto
    @JoinColumn(name = "produto_id", nullable = false)
    private Produto produto;

    private int quantidade;
    private double precoAplicado;
    public ItemVenda(Produto produto, int quantidade, double precoAplicado) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoAplicado = precoAplicado;
    }
    public double calcularSubtotal() {
        return this.quantidade * this.precoAplicado;
    }
}
