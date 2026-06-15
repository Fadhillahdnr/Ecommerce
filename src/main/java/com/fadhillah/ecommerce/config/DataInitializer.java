package com.fadhillah.ecommerce.config;

import com.fadhillah.ecommerce.entity.Role;
import com.fadhillah.ecommerce.repository.RoleRepository;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public ApplicationRunner initializeRoles(RoleRepository roleRepository) {
        return args -> {
            if (roleRepository.findByName("ROLE_USER").isEmpty()) {
                Role userRole = new Role("ROLE_USER");
                roleRepository.save(userRole);
                System.out.println("Default ROLE_USER created");
            }
        };
    }
}
