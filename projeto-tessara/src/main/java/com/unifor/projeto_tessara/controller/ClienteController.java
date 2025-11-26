package com.unifor.projeto_tessara.controller;

import com.unifor.projeto_tessara.dto.ClienteRequestDTO;
import com.unifor.projeto_tessara.dto.ClienteResponseDTO;
import com.unifor.projeto_tessara.entity.Cliente;
import com.unifor.projeto_tessara.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping("/registrar")
    public ResponseEntity<ClienteResponseDTO> registrar(@RequestBody ClienteRequestDTO requestDTO) {
        Cliente novoCliente = requestDTO.toEntity();
        ClienteResponseDTO response = clienteService.registrarCliente(novoCliente);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @PostMapping("/login")
    public ResponseEntity<ClienteResponseDTO> login(@RequestBody Map<String, String> loginData) {
        String email = loginData.get("email");
        String senha = loginData.get("senha");

        if (email == null || senha == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        ClienteResponseDTO cliente = clienteService.autenticar(email, senha);
        return ResponseEntity.ok(cliente);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> buscarPerfil(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
    }
}
