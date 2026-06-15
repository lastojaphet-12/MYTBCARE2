package com.laston.medication_monitoring_system.users.controller;

import com.laston.medication_monitoring_system.users.dto.AuthRequest;
import com.laston.medication_monitoring_system.users.dto.AuthResponse;
import com.laston.medication_monitoring_system.users.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody AuthRequest request) {
        return new ResponseEntity<>(authService.register(request), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<java.util.Map<String, String>> forgotPassword(@Valid @RequestBody com.laston.medication_monitoring_system.users.dto.ForgotRequest request) {
        java.util.UUID token = authService.forgotPassword(request);
        return ResponseEntity.ok(java.util.Map.of("token", token.toString()));
    }

    @PostMapping("/reset-password")
    public ResponseEntity<java.util.Map<String, String>> resetPassword(@Valid @RequestBody com.laston.medication_monitoring_system.users.dto.ResetRequest request) {
        authService.resetPassword(request);
        return ResponseEntity.ok(java.util.Map.of("message", "Password reset successful"));
    }
}
