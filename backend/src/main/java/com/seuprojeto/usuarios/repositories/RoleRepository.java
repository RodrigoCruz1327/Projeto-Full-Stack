package com.seuprojeto.usuarios.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.seuprojeto.usuarios.models.RoleModel;

@Repository
public interface RoleRepository extends JpaRepository<RoleModel, Long> { // <<-- mudou de UUID para Long

    Optional<RoleModel> findByRoleName(String roleName);
}
