package com.rollerspeed.security;

import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.rollerspeed.repository.RoleRepository;
import com.rollerspeed.repository.UserRepository;

@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner init(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
        return args -> {
            var adminRole = roleRepo.findByName("ROLE_ADMIN").orElseGet(() -> roleRepo.save(new Role("ROLE_ADMIN")));
            var userRole = roleRepo.findByName("ROLE_USER").orElseGet(() -> roleRepo.save(new Role("ROLE_USER")));
            if (userRepo.findByUsername("admin").isEmpty()) {
                var admin = new UserEntity();
                admin.setUsername("admin");
                admin.setPassword(encoder.encode("admin1234"));
                admin.setRoles(Set.of(adminRole, userRole));
                userRepo.save(admin);
            }
        };
    }
}