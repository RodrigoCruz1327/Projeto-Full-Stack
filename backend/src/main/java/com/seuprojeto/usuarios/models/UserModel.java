package com.seuprojeto.usuarios.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

// Entidade JPA que representa a tabela de usuários
@Entity
@Table(name = "tb_users")
public class UserModel {

    // Chave primária do usuário
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    // Nome obrigatório
    @NotBlank(message = "O nome é obrigatório")
    private String nome;

    // Email único e obrigatório no banco
    @Email(message = "E-mail inválido")
    @Column(unique = true, nullable = false)
    private String email;

    // Senha obrigatória (armazenada já criptografada)
    @NotBlank(message = "A senha é obrigatória")
    private String senha;

    // Relação Many-to-Many com roles
    // Um usuário pode ter várias roles
    // E uma role pode pertencer a vários usuários
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "tb_user_roles", // tabela intermediária
        joinColumns = @JoinColumn(name = "user_id"), // FK do usuário
        inverseJoinColumns = @JoinColumn(name = "role_id") // FK da role
    )
    private Set<RoleModel> roles = new HashSet<>();

    // ======================
    // GETTERS E SETTERS
    // ======================

    public UUID getId() { 
        return id; 
    }

    public void setId(UUID id) { 
        this.id = id; 
    }

    public String getNome() { 
        return nome; 
    }

    public void setNome(String nome) { 
        this.nome = nome; 
    }

    public String getEmail() { 
        return email; 
    }

    public void setEmail(String email) { 
        this.email = email; 
    }

    public String getSenha() { 
        return senha; 
    }

    public void setSenha(String senha) { 
        this.senha = senha; 
    }

    public Set<RoleModel> getRoles() { 
        return roles; 
    }

    public void setRoles(Set<RoleModel> roles) { 
        this.roles = roles; 
    }
}