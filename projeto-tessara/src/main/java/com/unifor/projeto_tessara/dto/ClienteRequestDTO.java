package com.unifor.projeto_tessara.dto;

import com.unifor.projeto_tessara.entity.Cliente;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClienteRequestDTO {

    private String nome;
    private String email;
    private String senha;
    private LocalDate dataNascimento;

    public Cliente toEntity() {
        Cliente cliente = new Cliente();
        cliente.setNome(this.nome);
        cliente.setEmail(this.email);
        cliente.setSenha(this.senha);
        cliente.setDataNascimento(this.dataNascimento);
        return cliente;
    }
}
