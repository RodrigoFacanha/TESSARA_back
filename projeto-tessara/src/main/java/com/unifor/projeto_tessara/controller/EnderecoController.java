package com.unifor.projeto_tessara.controller;

import com.unifor.projeto_tessara.entity.Endereco;
import com.unifor.projeto_tessara.service.EnderecoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes/{clienteId}/enderecos")
public class EnderecoController {

    @Autowired
    private EnderecoService enderecoService;
    @PostMapping
    public ResponseEntity<Endereco> adicionarEndereco(
            @PathVariable Long clienteId,
            @RequestBody Endereco novoEndereco) {

        Endereco enderecoSalvo = enderecoService.adicionarEndereco(clienteId, novoEndereco);

        return new ResponseEntity<>(enderecoSalvo, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Endereco>> listarEnderecosDoCliente(@PathVariable Long clienteId) {

        List<Endereco> enderecos = enderecoService.listarEnderecosDoCliente(clienteId);

        if (enderecos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(enderecos);
    }
    @GetMapping("/{enderecoId}")
    public ResponseEntity<Endereco> buscarEndereco(
            @PathVariable Long enderecoId,
            @PathVariable Long clienteId) {
        Endereco endereco = enderecoService.buscarPorId(enderecoId);

        if (!endereco.getCliente().getId().equals(clienteId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build(); // 403 Proibido
        }
        return ResponseEntity.ok(endereco);
    }
}