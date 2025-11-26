package com.unifor.projeto_tessara.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemVendaDTO {
    private Long produtoId;

    private Integer quantidade;
}
