package com.unifor.projeto_tessara.service;

import com.unifor.projeto_tessara.dto.ClienteResponseDTO;
import com.unifor.projeto_tessara.entity.Cliente;
import com.unifor.projeto_tessara.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public ClienteResponseDTO registrarCliente(Cliente novoCliente) {
        if (clienteRepository.findByEmail(novoCliente.getEmail()).isPresent()) {
            throw new RuntimeException("O email já está cadastrado.");
        }
        Cliente clienteSalvo = clienteRepository.save(novoCliente);
        return new ClienteResponseDTO(clienteSalvo);
    }
    public ClienteResponseDTO autenticar(String email, String senha) {
        Cliente cliente = clienteRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));
        if (cliente.getSenha().equals(senha)) {
            return new ClienteResponseDTO(cliente);
        } else {
            throw new RuntimeException("Senha incorreta.");
        }
    }
}
