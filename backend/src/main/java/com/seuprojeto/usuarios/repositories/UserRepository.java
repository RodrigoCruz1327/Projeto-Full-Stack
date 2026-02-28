package com.seuprojeto.usuarios.repositories;

import com.seuprojeto.usuarios.models.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

// Indica que é um componente de acesso a dados
@Repository
// <UserModel, UUID>
// UserModel = entidade
// UUID = tipo da chave primária
public interface UserRepository extends JpaRepository<UserModel, UUID> {

    // Busca um usuário pelo e-mail
    // O Spring cria automaticamente a query com base no nome do método
    Optional<UserModel> findByEmail(String email);

    // Verifica se já existe um usuário com determinado e-mail
    boolean existsByEmail(String email);
}