package com.seuprojeto.usuarios.seeder;

import com.seuprojeto.usuarios.models.RoleModel;
import com.seuprojeto.usuarios.repositories.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// Marca como componente Spring (executado automaticamente)
@Component
public class RoleSeeder implements CommandLineRunner {

    // Injeção de dependência
    private final RoleRepository roleRepository;

    // Construtor
    public RoleSeeder(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    // Executa ao iniciar a aplicação
    @Override
    public void run(String... args) {

        // Só cria as roles se não existir nenhuma no banco
        if (roleRepository.count() == 0) {

            RoleModel user = new RoleModel();
            user.setRoleName("ROLE_USER");

            RoleModel admin = new RoleModel();
            admin.setRoleName("ROLE_ADMIN");

            // Salva no banco
            roleRepository.save(user);
            roleRepository.save(admin);

            System.out.println("Seeder: Roles criadas");
        } else {
            System.out.println("Seeder: Roles já existem no banco.");
        }
    }
}