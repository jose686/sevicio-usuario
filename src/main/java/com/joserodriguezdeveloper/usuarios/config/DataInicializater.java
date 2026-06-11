package com.joserodriguezdeveloper.usuarios.config;


import com.joserodriguezdeveloper.usuarios.modelo.Roles;
import com.joserodriguezdeveloper.usuarios.modelo.User;
import com.joserodriguezdeveloper.usuarios.repositorio.RolesRepository;
import com.joserodriguezdeveloper.usuarios.repositorio.UserRepository;
import com.joserodriguezdeveloper.usuarios.servicios.IRolesService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class DataInicializater {

    @Bean
    CommandLineRunner initRoles(RolesRepository rolesRepository, UserRepository userRepository,
                                PasswordEncoder passwordEncoder, IRolesService iRolesService) {
        return args -> {

            if (rolesRepository.findByName("ROLE_ADMIN").isEmpty()) {
                rolesRepository.save(new Roles(null, "ROLE_ADMIN", new HashSet<>()));
            }

            if (rolesRepository.findByName("ROLE_USER").isEmpty()) {
                rolesRepository.save(new Roles(null, "ROLE_USER", new HashSet<>()));
            }

            if (userRepository.findByUsername("admin").isEmpty()) {
                User adminUser = new User();
                adminUser.setUsername("admin");
                adminUser.setPassword(passwordEncoder.encode("admin123"));
                adminUser.setEmail("admin@tienda.com");

                // ¡AQUÍ TAMBIÉN CAMBIAMOS LA BÚSQUEDA!
                Roles adminRole = iRolesService.buscarPorNombre("ROLE_ADMIN").orElseThrow(() -> new RuntimeException("Error: Rol ROLE_ADMIN no encontrado"));
                Roles userRole = iRolesService.buscarPorNombre("ROLE_USER").orElseThrow(() -> new RuntimeException("Error: Rol ROLE_USER no encontrado"));

                Set<Roles> roles = new HashSet<>();
                roles.add(adminRole);
                roles.add(userRole);
                adminUser.setRoles(roles);

                userRepository.save(adminUser);
                System.out.println("Usuario 'admin' creado con éxito.");
            }
        };
    }
}
