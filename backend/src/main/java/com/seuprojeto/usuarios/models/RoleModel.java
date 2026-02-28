package com.seuprojeto.usuarios.models;

import jakarta.persistence.*;

// Marca a classe como entidade JPA (tabela no banco)
@Entity
public class RoleModel {

    // Chave primária da tabela
    @Id

    // ID gerado automaticamente pelo banco (auto incremento)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nome da role (ex: ROLE_ADMIN, ROLE_USER)
    private String roleName;

    // ======================
    // GETTERS E SETTERS
    // ======================

    // Retorna o ID
    public Long getId() { 
        return id; 
    }

    // Define o ID
    public void setId(Long id) { 
        this.id = id; 
    }

    // Retorna o nome da role
    public String getRoleName() { 
        return roleName; 
    }

    // Define o nome da role
    public void setRoleName(String roleName) { 
        this.roleName = roleName; 
    }
}