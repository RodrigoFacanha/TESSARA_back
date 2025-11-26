package com.unifor.projeto_tessara.service;

import com.unifor.projeto_tessara.entity.Cliente;
import com.unifor.projeto_tessara.entity.Endereco;
import com.unifor.projeto_tessara.repository.ClienteRepository;
import com.unifor.projeto_tessara.repository.EnderecoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class EnderecoService {
    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public Endereco adicionarEndereco(Long clienteId, Endereco novoEndereco) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado."));
        novoEndereco.setCliente(cliente);
        return enderecoRepository.save(novoEndereco);
    }
    public List<Endereco> listarEnderecosDoCliente(Long clienteId) {
        return enderecoRepository.findByClienteId(clienteId);
    }
    public Endereco buscarPorId(Long enderecoId) {
        return enderecoRepository.findById(enderecoId)
                .orElseThrow(() -> new RuntimeException("Endereço não encontrado."));
    }
}
