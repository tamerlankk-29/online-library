package com.example.demo.config;

import com.example.demo.entity.Role;
import com.example.demo.entity.RoleName;
import com.example.demo.entity.User;
import com.example.demo.entity.UserStatus;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initAdmin(UserRepository users, RoleRepository roles, PasswordEncoder encoder) {
        return args -> {
            if (users.findByEmail("admin@library.local").isEmpty()) {
                Role admin = roles.findByName(RoleName.ADMIN).orElseThrow();
                Role librarian = roles.findByName(RoleName.LIBRARIAN).orElseThrow();
                User u = User.builder()
                        .email("admin@library.local")
                        .passwordHash(encoder.encode("Admin#12345"))
                        .fullName("System Administrator")
                        .status(UserStatus.ACTIVE)
                        .roles(Set.of(admin, librarian))
                        .build();
                users.save(u);
            }
        };
    }
}
