package com.unifor.projeto_tessara.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vendas")
@Getter
@Setter
@NoArgsConstructor
public class Venda {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "endereco_entrega_id", nullable = false)
    private Endereco enderecoEntrega;

    private LocalDateTime dataHora;

    @OneToMany(mappedBy = "venda", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemVenda> itensVendidos = new ArrayList<>();

    private double valorTotal = 0.0;

    private String metodoPagamento;

    private String status;

    public Venda(String metodoPagamento){
        this.dataHora = LocalDateTime.now();
        this.metodoPagamento = metodoPagamento;
    }
    @PrePersist
    public void prePersist() {
        this.dataHora = LocalDateTime.now();
    }
    public double recalcularValorTotal() {
        this.valorTotal = this.itensVendidos.stream()
                .mapToDouble(ItemVenda::calcularSubtotal)
                .sum();
        return this.valorTotal;
    }
}
