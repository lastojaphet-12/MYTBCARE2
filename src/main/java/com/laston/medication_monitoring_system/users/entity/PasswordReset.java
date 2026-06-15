package com.laston.medication_monitoring_system.users.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "password_resets")
public class PasswordReset {

    @Id
    @Column(name = "token", nullable = false, updatable = false)
    private UUID token;

    @Column(nullable = false)
    private String username;

    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    public PasswordReset() {}

    public PasswordReset(UUID token, String username, LocalDateTime expiresAt) {
        this.token = token;
        this.username = username;
        this.expiresAt = expiresAt;
    }

    public UUID getToken() { return token; }
    public String getUsername() { return username; }
    public LocalDateTime getExpiresAt() { return expiresAt; }
}
