package com.unifor.projeto_tessara.controller;

import com.unifor.projeto_tessara.dto.VendaDTO;
import com.unifor.projeto_tessara.entity.Venda;
import com.unifor.projeto_tessara.service.VendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vendas")
public class VendaController {

    @Autowired
    private VendaService vendaService;
    @PostMapping
    public ResponseEntity<Venda> processarVenda(@RequestBody VendaDTO vendaRequest) {

        Venda vendaProcessada = vendaService.processarNovoPedido(vendaRequest);

        return new ResponseEntity<>(vendaProcessada, HttpStatus.CREATED);
    }
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Venda>> listarPedidosDoCliente(@PathVariable Long clienteId) {
        List<Venda> vendas = vendaService.listarVendasPorCliente(clienteId);
        if (vendas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(vendas);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Venda> buscarVendaPorId(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
    @PutMapping("/{id}/status")
    public ResponseEntity<Venda> atualizarStatus(@PathVariable Long id, @RequestBody Map<String, String> statusData) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}