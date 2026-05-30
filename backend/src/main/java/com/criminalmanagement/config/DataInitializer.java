package com.criminalmanagement.config;

import com.criminalmanagement.entity.UserEntity;
import com.criminalmanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
    @Bean
    public CommandLineRunner initializeAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            if (userRepository.count() == 0) {
                UserEntity admin = new UserEntity("admin", passwordEncoder.encode("admin123"), "ADMIN");
                userRepository.save(admin);
            }
        };
    }
}
