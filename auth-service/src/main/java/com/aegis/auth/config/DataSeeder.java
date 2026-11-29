package com.aegis.auth.config;

import com.aegis.auth.entity.User;
import com.aegis.auth.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/**
 * Creates the demo users on startup. If a user already exists with a wrong/placeholder
 * hash (the cause of the old 500 on /api/auth/login), its password is reset to password123.
 */
@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedUsers(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            String[][] users = {
                    {"admin1", "admin1@aegis.com", "ADMIN"},
                    {"dispatcher1", "dispatcher1@aegis.com", "DISPATCHER"},
                    {"responder1", "responder1@aegis.com", "RESPONDER"}
            };
            String rawPassword = "password123";

            for (String[] u : users) {
                User user = userRepository.findByUsername(u[0]).orElse(null);
                if (user == null) {
                    userRepository.save(new User(u[0], passwordEncoder.encode(rawPassword), u[1], u[2]));
                    System.out.println("[AEGIS] Created demo user " + u[0] + " / " + rawPassword);
                } else if (user.getPassword() == null || !passwordEncoder.matches(rawPassword, user.getPassword())) {
                    user.setPassword(passwordEncoder.encode(rawPassword));
                    if (user.getRole() == null) {
                        user.setRole(u[2]);
                    }
                    userRepository.save(user);
                    System.out.println("[AEGIS] Reset password hash for " + u[0]);
                }
            }
        };
    }
}
