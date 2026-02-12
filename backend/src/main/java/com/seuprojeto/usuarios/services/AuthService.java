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

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       JwtUtil jwtUtil,
                       BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthResponseDto register(RegisterUserDto dto) {
        if (userRepository.existsByEmail(dto.email())) {
            throw new IllegalArgumentException("E-mail já cadastrado");
        }

        UserModel user = new UserModel();
        user.setNome(dto.nome());
        user.setEmail(dto.email());
        user.setSenha(passwordEncoder.encode(dto.senha()));

        RoleModel defaultRole = roleRepository.findByRoleName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role ROLE_USER não encontrada"));

        user.getRoles().add(defaultRole);
        userRepository.save(user);

        String rolesJoin = user.getRoles().stream()
                .map(RoleModel::getRoleName)
                .collect(Collectors.joining(","));

        String token = jwtUtil.generateToken(user.getEmail(), rolesJoin);

        return new AuthResponseDto(token, user.getNome(), user.getEmail(), rolesJoin);
    }

    public AuthResponseDto login(AuthRequestDto dto) {
        UserModel user = userRepository.findByEmail(dto.email())
                .orElseThrow(() -> new IllegalArgumentException("Credenciais inválidas"));

        if (!passwordEncoder.matches(dto.senha(), user.getSenha())) {
            throw new IllegalArgumentException("Credenciais inválidas");
        }

        String rolesJoin = user.getRoles().stream()
                .map(RoleModel::getRoleName)
                .collect(Collectors.joining(","));

        String token = jwtUtil.generateToken(user.getEmail(), rolesJoin);

        return new AuthResponseDto(token, user.getNome(), user.getEmail(), rolesJoin);
    }
}
