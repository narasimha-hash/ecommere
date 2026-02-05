package com.codegnan;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import entity.User;
import repository.UserRepository;

@SpringBootApplication
public class VajraRetailsApplication {

    public static void main(String[] args) {
        SpringApplication.run(VajraRetailsApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Check if admin exists, if not, create one
            if (!userRepository.existsByEmail("admin@vajra.com")) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setEmail("admin@vajra.com");
                admin.setPassword(passwordEncoder.encode("admin123")); // Default Password
                admin.setRole(User.Role.ADMIN);
                admin.setEnabled(true);
                userRepository.save(admin);
                System.out.println("✅ DEFAULT ADMIN USER CREATED: admin@vajra.com / admin123");
            }
        };
    }
}