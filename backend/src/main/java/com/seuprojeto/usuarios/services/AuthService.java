package com.seuprojeto.usuarios.services;

import com.seuprojeto.usuarios.dtos.AuthRequestDto;
import com.seuprojeto.usuarios.dtos.AuthResponseDto;
import com.seuprojeto.usuarios.dtos.RegisterUserDto;
import com.seuprojeto.usuarios.models.RoleModel;
import com.seuprojeto.usuarios.models.UserModel;
import com.seuprojeto.usuarios.repositories.RoleRepository;
import com.seuprojeto.usuarios.repositories.UserRepository;
import com.seuprojeto.usuarios.security.JwtUtil;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

// Marca como serviço do Spring
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder;

    // Injeção de dependências via construtor
    public AuthService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       JwtUtil jwtUtil,
                       BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // REGISTRO DE USUÁRIO
    // =========================
    public AuthResponseDto register(RegisterUserDto dto) {

        // Verifica se o e-mail já está cadastrado
        if (userRepository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("E-mail já cadastrado");
        }

        // Cria novo usuário
        UserModel user = new UserModel();
        user.setNome(dto.nome());
        user.setEmail(dto.email());

        // Criptografa a senha antes de salvar
        user.setSenha(passwordEncoder.encode(dto.senha()));

        // Busca a role padrão
        RoleModel defaultRole = roleRepository.findByRoleName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role ROLE_USER não encontrada"));

        // Adiciona role ao usuário
        user.getRoles().add(defaultRole);

        // Salva no banco
        userRepository.save(user);

        // Junta as roles em uma String separada por vírgula
        String rolesJoin = user.getRoles().stream()
                .map(RoleModel::getRoleName)
                .collect(Collectors.joining(","));

        // Gera o token JWT
        String token = jwtUtil.generateToken(user.getEmail(), rolesJoin);

        // Retorna resposta com token e dados do usuário
        return new AuthResponseDto(token, user.getNome(), user.getEmail(), rolesJoin);
    }

    // =========================
    // LOGIN
    // =========================
    public AuthResponseDto login(AuthRequestDto dto) {

        // Busca usuário pelo e-mail
        UserModel user = userRepository.findByEmail(dto.email())
                .orElseThrow(() -> new IllegalArgumentException("Credenciais inválidas"));

        // Verifica se a senha está correta
        if (!passwordEncoder.matches(dto.senha(), user.getSenha())) {
            throw new IllegalArgumentException("Credenciais inválidas");
        }

        // Junta as roles
        String rolesJoin = user.getRoles().stream()
                .map(RoleModel::getRoleName)
                .collect(Collectors.joining(","));

        // Gera token JWT
        String token = jwtUtil.generateToken(user.getEmail(), rolesJoin);

        return new AuthResponseDto(token, user.getNome(), user.getEmail(), rolesJoin);
    }
}