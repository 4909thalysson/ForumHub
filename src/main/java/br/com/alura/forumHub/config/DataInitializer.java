package br.com.alura.forumHub.config;

import br.com.alura.forumHub.model.Role;
import br.com.alura.forumHub.model.Usuario;
import br.com.alura.forumHub.repository.RoleRepository;
import br.com.alura.forumHub.repository.UsuarioRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;

@Configuration
public class DataInitializer {

    @Bean
    public ApplicationRunner init(
            RoleRepository roleRepository,
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            Role adminRole = roleRepository.findByNome("ROLE_ADMIN");
            if (adminRole == null) {
                adminRole = new Role();
                adminRole.setNome("ROLE_ADMIN");
                roleRepository.save(adminRole);
            }

            Role userRole = roleRepository.findByNome("ROLE_USER");
            if (userRole == null) {
                userRole = new Role();
                userRole.setNome("ROLE_USER");
                roleRepository.save(userRole);
            }

            if (usuarioRepository.findByEmail("user@email.com").isEmpty()) {
                Usuario admin = new Usuario();
                admin.setNome("user");
                admin.setEmail("user@email.com");
                admin.setSenha(passwordEncoder.encode("654321"));
                admin.setRoles(new HashSet<>(Set.of(adminRole)));
                usuarioRepository.save(admin);
            }

            if (usuarioRepository.findByEmail("normal@email.com").isEmpty()) {
                Usuario normal = new Usuario();
                normal.setNome("normal");
                normal.setEmail("normal@email.com");
                normal.setSenha(passwordEncoder.encode("123456"));
                normal.setRoles(new HashSet<>(Set.of(userRole)));
                usuarioRepository.save(normal);
            }
        };
    }
}