package com.eventopia.config;

import com.eventopia.entity.Role;
import com.eventopia.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final RoleRepository roleRepository;

    @Override
    public void run(String... args) throws Exception {
        if (roleRepository.findByName("ROLE_USER").isEmpty()) {
            roleRepository.save(Role.builder()
                    .name("ROLE_USER")
                    .description("Regular user")
                    .build());
        }

        if (roleRepository.findByName("ROLE_ADMIN").isEmpty()) {
            roleRepository.save(Role.builder()
                    .name("ROLE_ADMIN")
                    .description("Administrator")
                    .build());
        }

        if (roleRepository.findByName("ROLE_ORGANIZER").isEmpty()) {
            roleRepository.save(Role.builder()
                    .name("ROLE_ORGANIZER")
                    .description("Event organizer")
                    .build());
        }
    }
}
