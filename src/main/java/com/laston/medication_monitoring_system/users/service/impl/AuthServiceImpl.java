package com.laston.medication_monitoring_system.users.service.impl;

import com.laston.medication_monitoring_system.users.dto.AuthRequest;
import com.laston.medication_monitoring_system.users.dto.AuthResponse;
import com.laston.medication_monitoring_system.users.entity.User;
import com.laston.medication_monitoring_system.users.repository.UserRepository;
import com.laston.medication_monitoring_system.users.service.AuthService;
import com.laston.medication_monitoring_system.security.JwtService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

        private final UserRepository userRepository;
        private final PasswordEncoder passwordEncoder;
        private final JwtService jwtService;
        private final UserDetailsService userDetailsService;
        private final com.laston.medication_monitoring_system.users.repository.PasswordResetRepository passwordResetRepository;

    public AuthServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            UserDetailsService userDetailsService,
            com.laston.medication_monitoring_system.users.repository.PasswordResetRepository passwordResetRepository
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
                this.passwordResetRepository = passwordResetRepository;
        }

    // =========================
    // REGISTER
    // =========================
    @Override
    public AuthResponse register(AuthRequest request) {

        if (userRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("Username is already taken");
        }

        User user = new User();
        user.setUsername(request.username());

        // 🔥 IMPORTANT: encode ONLY ONCE
        String hashedPassword = passwordEncoder.encode(request.password());
        user.setPassword(hashedPassword);

        user.setRole(request.role() != null ? request.role().toUpperCase() : "PATIENT");
        user.setEmail(request.email() != null
                ? request.email()
                : request.username() + "@medmonitor.com");

        user.setPhone(request.phone() != null
                ? request.phone()
                : "+255000000000");

        user.setActive(true);
        user.setVerified(false);

        User savedUser = userRepository.save(user);

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(savedUser.getUsername());

        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getRole(),
                token
        );
    }

    // =========================
    // LOGIN
    // =========================
    @Override
    @Transactional(readOnly = true)
    public AuthResponse login(AuthRequest request) {

        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid username or password")
                );

        boolean matches = passwordEncoder.matches(
                request.password(),
                user.getPassword()
        );

        if (!matches) {
            throw new IllegalArgumentException("Invalid username or password");
        }

        UserDetails userDetails =
                userDetailsService.loadUserByUsername(user.getUsername());

        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                token
        );
    }

        @Override
        public java.util.UUID forgotPassword(com.laston.medication_monitoring_system.users.dto.ForgotRequest request) {
                User user = userRepository.findByUsername(request.username())
                                .orElseThrow(() -> new IllegalArgumentException("User not found"));

                // Generate a token and store it
                java.util.UUID token = java.util.UUID.randomUUID();
                java.time.LocalDateTime expiresAt = java.time.LocalDateTime.now().plusMinutes(30);

                com.laston.medication_monitoring_system.users.entity.PasswordReset reset =
                                new com.laston.medication_monitoring_system.users.entity.PasswordReset(token, user.getUsername(), expiresAt);

                passwordResetRepository.save(reset);

                // In a real app we'd email the token. Here we return it so frontend can use it.
                return token;
        }

        @Override
        public void resetPassword(com.laston.medication_monitoring_system.users.dto.ResetRequest request) {
                if (!request.newPassword().equals(request.confirmPassword())) {
                        throw new IllegalArgumentException("Passwords do not match");
                }

                java.util.UUID token;
                try {
                        token = java.util.UUID.fromString(request.token());
                } catch (Exception e) {
                        throw new IllegalArgumentException("Invalid token");
                }

                com.laston.medication_monitoring_system.users.entity.PasswordReset reset =
                                passwordResetRepository.findByToken(token)
                                                .orElseThrow(() -> new IllegalArgumentException("Invalid or expired token"));

                if (reset.getExpiresAt().isBefore(java.time.LocalDateTime.now())) {
                        throw new IllegalArgumentException("Token expired");
                }

                User user = userRepository.findByUsername(reset.getUsername())
                                .orElseThrow(() -> new IllegalArgumentException("User not found"));

                user.setPassword(passwordEncoder.encode(request.newPassword()));
                userRepository.save(user);

                passwordResetRepository.delete(reset);
        }
}