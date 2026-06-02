package com.nexora.backend.config;

import com.nexora.backend.auth.entity.Role;
import com.nexora.backend.auth.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) {

        if (roleRepository.findByName("USER").isEmpty()) {

            Role role = Role.builder()
                    .name("USER")
                    .build();

            roleRepository.save(role);
        }

        if (roleRepository.findByName("ADMIN").isEmpty()) {

            Role role = Role.builder()
                    .name("ADMIN")
                    .build();

            roleRepository.save(role);
        }
    }
}