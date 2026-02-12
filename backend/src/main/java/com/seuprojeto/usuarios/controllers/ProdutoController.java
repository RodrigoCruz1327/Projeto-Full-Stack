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

@RestController
@RequestMapping("/api/v1/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    // ============================
    //       CRIAR
    // ============================
    @PostMapping
    public ResponseEntity<?> criar(@RequestBody @Valid ProdutoRecordDto dto) {
        try {
            ProdutoResponseDto criado = produtoService.criar(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(criado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    // ============================
    //   LISTAR TODOS
    // ============================
    @GetMapping
    public ResponseEntity<List<ProdutoResponseDto>> listar() {
        return ResponseEntity.ok(produtoService.listarTodos());
    }

    // ============================
    //     BUSCAR POR ID
    // ============================
    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable UUID id) {
        try {
            ProdutoResponseDto produto = produtoService.buscarPorId(id);
            return ResponseEntity.ok(produto);
        } catch (IllegalArgumentException e) {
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
            ProdutoResponseDto atualizado = produtoService.atualizar(id, dto);
            return ResponseEntity.ok(atualizado);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }

    // ============================
    //        DELETAR
    // ============================
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable UUID id) {
        try {
            produtoService.deletar(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404).body(e.getMessage());
        }
    }
}
