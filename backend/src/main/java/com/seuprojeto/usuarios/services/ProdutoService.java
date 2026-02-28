package com.seuprojeto.usuarios.services;

import com.seuprojeto.usuarios.dtos.ProdutoRecordDto;
import com.seuprojeto.usuarios.dtos.ProdutoResponseDto;
import com.seuprojeto.usuarios.exceptions.ResourceNotFoundException;
import com.seuprojeto.usuarios.models.ProdutoModel;
import com.seuprojeto.usuarios.repositories.ProdutoRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

// Camada de regra de negócio dos produtos
@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    // Injeção de dependência via construtor
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    // =========================
    // CREATE
    // =========================
    public ProdutoResponseDto criar(@Valid ProdutoRecordDto dto) {

        ProdutoModel produto = new ProdutoModel();
        produto.setNome(dto.nome());
        produto.setValor(dto.valor());

        produtoRepository.save(produto);

        return ProdutoResponseDto.fromEntity(produto);
    }

    // =========================
    // READ - LISTAR TODOS
    // =========================
    public List<ProdutoResponseDto> listarTodos() {

        return produtoRepository.findAll()
                .stream()
                .map(ProdutoResponseDto::fromEntity)
                .toList();
    }

    // =========================
    // READ - BUSCAR POR ID
    // =========================
    public ProdutoResponseDto buscarPorId(UUID id) {

        ProdutoModel produto = produtoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Produto não encontrado")
                );

        return ProdutoResponseDto.fromEntity(produto);
    }

    // =========================
    // UPDATE
    // =========================
    public ProdutoResponseDto atualizar(UUID id, @Valid ProdutoRecordDto dto) {

        ProdutoModel produto = produtoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Produto não encontrado")
                );

        produto.setNome(dto.nome());
        produto.setValor(dto.valor());

        produtoRepository.save(produto);

        return ProdutoResponseDto.fromEntity(produto);
    }

    // =========================
    // DELETE
    // =========================
    public void deletar(UUID id) {

        ProdutoModel produto = produtoRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Produto não encontrado")
                );

        produtoRepository.delete(produto);
    }
}