package com.seuprojeto.usuarios.seeder;

import com.seuprojeto.usuarios.models.RoleModel;
import com.seuprojeto.usuarios.repositories.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RoleSeeder implements CommandLineRunner {

    private final RoleRepository roleRepository;

    public RoleSeeder(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) {
        if (roleRepository.count() == 0) {
            RoleModel user = new RoleModel();
            user.setRoleName("ROLE_USER");

            RoleModel admin = new RoleModel();
            admin.setRoleName("ROLE_ADMIN");

            roleRepository.save(user);
            roleRepository.save(admin);

            System.out.println("Seeder: Roles criadas");
        }
    }
}
