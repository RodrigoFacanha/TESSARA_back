package com.unifor.projeto_tessara.service;

import com.unifor.projeto_tessara.entity.Produto;
import com.unifor.projeto_tessara.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {
    private static final double PRECO_FIXO = 10.00;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Transactional
    public Produto cadastrarNovoProduto(Produto novoProduto) {
        novoProduto.setPrecoVenda(PRECO_FIXO);
        if (novoProduto.getQuantidadeEmEstoque() < 0) {
            novoProduto.setQuantidadeEmEstoque(0);
        }
        return produtoRepository.save(novoProduto);
    }
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }
    public Optional<Produto> buscarPorId(Long id) {
        return produtoRepository.findById(id);
    }
    @Transactional
    public Produto reporEstoque(Long produtoId, int quantidadeAdicional) {
        if (quantidadeAdicional <= 0) {
            throw new IllegalArgumentException("A quantidade de reposição deve ser positiva.");
        }
        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado."));
        produto.adicionarEstoque(quantidadeAdicional);
        return produtoRepository.save(produto);
    }
    public List<Produto> buscarPorCategoria(String categoria) {
        return produtoRepository.findByCategoria(categoria);
    }
}

