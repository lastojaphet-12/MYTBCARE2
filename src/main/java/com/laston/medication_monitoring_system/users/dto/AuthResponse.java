package com.laston.medication_monitoring_system.users.dto;

import java.util.UUID;

public record AuthResponse(
        UUID id,
        String username,
        String role,
        String token
) {}
