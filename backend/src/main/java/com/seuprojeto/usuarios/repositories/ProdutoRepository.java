package com.seuprojeto.usuarios.repositories;

import com.seuprojeto.usuarios.models.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

// Interface que herda de JpaRepository
// <ProdutoModel, UUID> -> 
// ProdutoModel = entidade que o repository gerencia
// UUID = tipo da chave primária da entidade
public interface ProdutoRepository extends JpaRepository<ProdutoModel, UUID> {

    // Aqui você pode criar consultas personalizadas depois, por exemplo:
    // Optional<ProdutoModel> findByNome(String nome);

}