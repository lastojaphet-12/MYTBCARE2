package com.laston.medication_monitoring_system.security;

import com.laston.medication_monitoring_system.users.entity.User;
import com.laston.medication_monitoring_system.users.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DatabaseSeeder(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (userRepository.findByUsername("admin").isEmpty()) {

            System.out.println("⚠️ [SEEDER]: Creating admin user...");

            User adminUser = new User();

            adminUser.setUsername("admin");
            adminUser.setEmail("admin@mytbcare.com");
            adminUser.setPassword(passwordEncoder.encode("admin123"));

            // IMPORTANT: role format must match Spring Security
            adminUser.setRole("ROLE_ADMIN");

            adminUser.setPhone("+255000000000");
            adminUser.setActive(true);
            adminUser.setVerified(true);

            userRepository.save(adminUser);

            System.out.println("✅ [SEEDER]: Admin user created successfully!");
        } else {
            System.out.println("ℹ️ [SEEDER]: Admin user already exists. Skipping...");
        }
    }
}