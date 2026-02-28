package com.seuprojeto.usuarios.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.seuprojeto.usuarios.models.RoleModel;

// Marca como componente de repositório do Spring
@Repository
// <RoleModel, Long>
// RoleModel = entidade
// Long = tipo da chave primária (id)
public interface RoleRepository extends JpaRepository<RoleModel, Long> {

    // Método de consulta automática pelo nome da role
    // O Spring Data JPA cria a query sozinho baseado no nome do método
    Optional<RoleModel> findByRoleName(String roleName);
}