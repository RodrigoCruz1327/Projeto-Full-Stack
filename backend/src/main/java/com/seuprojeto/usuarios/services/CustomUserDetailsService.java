package com.seuprojeto.usuarios.services;

import com.seuprojeto.usuarios.models.RoleModel;
import com.seuprojeto.usuarios.models.UserModel;
import com.seuprojeto.usuarios.repositories.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

// Serviço responsável por integrar seu UserModel com o Spring Security
@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    // Injeção de dependência via construtor
    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Método obrigatório do Spring Security
    // Ele busca o usuário no banco pelo "username"
    // No seu caso, você está usando o EMAIL como username
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        // Busca usuário no banco
        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> 
                        new UsernameNotFoundException("Usuário não encontrado: " + email)
                );

        // Converte as roles (ROLE_USER, ROLE_ADMIN) em authorities do Spring
        Set<GrantedAuthority> authorities = user.getRoles().stream()
                .map(RoleModel::getRoleName) // pega o nome da role (String)
                .map(SimpleGrantedAuthority::new) // transforma em GrantedAuthority
                .collect(Collectors.toSet());

        // Retorna o usuário no formato que o Spring Security entende
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),   // username
                user.getSenha(),   // senha criptografada
                authorities        // permissões
        );
    }
}