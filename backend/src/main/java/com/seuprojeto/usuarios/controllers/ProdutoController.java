package com.seuprojeto.usuarios.controllers;

import com.seuprojeto.usuarios.dtos.ProdutoRecordDto;
import com.seuprojeto.usuarios.dtos.ProdutoResponseDto;
import com.seuprojeto.usuarios.services.ProdutoService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController // Define que é um controller REST (retorna JSON)
@RequestMapping("/api/v1/produtos") // Caminho base para todos endpoints de produto
public class ProdutoController {

    // Service responsável pela regra de negócio dos produtos
    private final ProdutoService produtoService;

    // Injeção de dependência via construtor
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // ============================
    //       CRIAR
    // ============================
    @PostMapping
    public ResponseEntity<?> criar(@RequestBody @Valid ProdutoRecordDto dto) {
        try {
            // Chama o service para criar o produto
            ProdutoResponseDto criado = produtoService.criar(dto);

            // Retorna 201 (Created) com o produto criado
            return ResponseEntity.status(HttpStatus.CREATED).body(criado);

        } catch (IllegalArgumentException e) {

            // Caso a regra de negócio dispare erro (ex: produto inválido),
            // retorna 400 (Bad Request) com a mensagem do erro
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    // ============================
    //   LISTAR TODOS
    // ============================
    @GetMapping
    public ResponseEntity<List<ProdutoResponseDto>> listar() {

        // Retorna 200 (OK) com a lista de todos os produtos
        return ResponseEntity.ok(produtoService.listarTodos());
    }

    // ============================
    //     BUSCAR POR ID
    // ============================
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable UUID id) {
        try {
            // Busca o produto pelo UUID informado na URL
            ProdutoResponseDto produto = produtoService.buscarPorId(id);

            // Retorna 200 (OK) se encontrado
            return ResponseEntity.ok(produto);

        } catch (IllegalArgumentException e) {

            // Caso o produto não exista, retorna 404 (Not Found)
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // ============================
    //        ATUALIZAR
    // ============================
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(
            @PathVariable UUID id,
            @RequestBody @Valid ProdutoRecordDto dto
    ) {
        try {
            // Atualiza o produto com base no ID e nos novos dados
            ProdutoResponseDto atualizado = produtoService.atualizar(id, dto);

            // Retorna 200 (OK) com o produto atualizado
            return ResponseEntity.ok(atualizado);

        } catch (IllegalArgumentException e) {

            // Se não encontrar o produto para atualizar, retorna 404
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // ============================
    //        DELETAR
    // ============================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable UUID id) {
        try {
            // Deleta o produto pelo ID
            produtoService.deletar(id);

            // Retorna 204 (No Content) indicando sucesso sem corpo de resposta
            return ResponseEntity.noContent().build();

        } catch (IllegalArgumentException e) {

            // Caso o produto não exista, retorna 404
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}