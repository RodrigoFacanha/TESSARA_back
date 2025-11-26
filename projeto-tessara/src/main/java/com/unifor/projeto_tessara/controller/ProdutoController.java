package com.unifor.projeto_tessara.controller;

import com.unifor.projeto_tessara.dto.ProdutoUpdateEstoqueDTO;
import com.unifor.projeto_tessara.entity.Produto;
import com.unifor.projeto_tessara.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;
    @GetMapping
    public ResponseEntity<List<Produto>> listarTodos() {
        List<Produto> produtos = produtoService.listarTodos();

        if (produtos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(produtos);
    }
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Produto>> buscarPorCategoria(@PathVariable String categoria) {

        List<Produto> produtos = produtoService.buscarPorCategoria(categoria);

        if (produtos.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(produtos);
    }
    @PostMapping
    public ResponseEntity<Produto> cadastrar(@RequestBody Produto novoProduto) {
        Produto produtoSalvo = produtoService.cadastrarNovoProduto(novoProduto);

        return new ResponseEntity<>(produtoSalvo, HttpStatus.CREATED);
    }
    @PutMapping("/{id}/estoque")
    public ResponseEntity<Produto> reporEstoque(
            @PathVariable Long id,
            @RequestBody ProdutoUpdateEstoqueDTO requestDTO) {
        Produto produtoAtualizado =
                produtoService.reporEstoque(id, requestDTO.getQuantidade());
        return ResponseEntity.ok(produtoAtualizado);
    }
}