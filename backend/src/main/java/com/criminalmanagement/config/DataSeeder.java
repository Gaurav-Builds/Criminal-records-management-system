package com.criminalmanagement.config;

import com.criminalmanagement.entity.UserEntity;
import com.criminalmanagement.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
// run in all profiles; you can restrict with @Profile("dev") if desired
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        String adminUsername = "admin";
        String defaultPassword = "admin123"; // change after first login

        if (userRepository.findByUsername(adminUsername).isEmpty()) {
            UserEntity admin = new UserEntity();
            admin.setUsername(adminUsername);
            admin.setPassword(passwordEncoder.encode(defaultPassword));
            admin.setRole("ADMIN");
            userRepository.save(admin);
            System.out.println("Created default admin user: 'admin' with password 'admin123' (please change immediately)");
        } else {
            System.out.println("Admin user already exists, skipping seeding.");
        }
    }
}
