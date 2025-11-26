package com.unifor.projeto_tessara.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VendaDTO {
    private Long clienteId;
    private Long enderecoId;
    private String metodoDePagamento;
    private List<ItemVendaDTO> itens;
}
