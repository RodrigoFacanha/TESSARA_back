package com.unifor.projeto_tessara.service;

import com.unifor.projeto_tessara.dto.ItemVendaDTO;
import com.unifor.projeto_tessara.dto.VendaDTO;
import com.unifor.projeto_tessara.entity.*;
import com.unifor.projeto_tessara.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class VendaService {

    private static final double PRECO_FIXO = 10.00;

    @Autowired private VendaRepository vendaRepository;
    @Autowired private ProdutoRepository produtoRepository;
    @Autowired private ClienteRepository clienteRepository;
    @Autowired private EnderecoRepository enderecoRepository;

    @Transactional
    public Venda processarNovoPedido(VendaDTO request) {

        Cliente cliente = clienteRepository.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado."));

        Endereco endereco = enderecoRepository.findById(request.getEnderecoId())
                .orElseThrow(() -> new RuntimeException("Endereço de entrega não encontrado."));
        Venda novaVenda = new Venda();
        novaVenda.setCliente(cliente);
        novaVenda.setEnderecoEntrega(endereco);
        novaVenda.setMetodoPagamento(request.getMetodoDePagamento());
        novaVenda.setStatus("PENDENTE");

        double valorTotalPedido = 0.0;
        for (ItemVendaDTO itemDto : request.getItens()) {
            Produto produto = produtoRepository.findById(itemDto.getProdutoId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado."));
            produto.subtrairEstoque(itemDto.getQuantidade());
            produtoRepository.save(produto);
            ItemVenda itemVenda = new ItemVenda(produto, itemDto.getQuantidade(), PRECO_FIXO);
            itemVenda.setVenda(novaVenda);
            novaVenda.getItensVendidos().add(itemVenda);

            valorTotalPedido += itemVenda.calcularSubtotal();
        }
        novaVenda.setValorTotal(valorTotalPedido);
        return vendaRepository.save(novaVenda);
    }
    public Venda buscarPorId(Long id) {
        return vendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado. ID: " + id));
    }
    public List<Venda> listarVendasPorCliente(Long clienteId) {
        return vendaRepository.findByClienteIdOrderByDataHoraDesc(clienteId);
    }
    @Transactional
    public Venda atualizarStatus(Long id, String novoStatus) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda (Pedido) não encontrado. ID: " + id));
        venda.setStatus(novoStatus);
        return vendaRepository.save(venda);
    }
}
