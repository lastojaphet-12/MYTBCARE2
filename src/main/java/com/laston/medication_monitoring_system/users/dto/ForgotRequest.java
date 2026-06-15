package com.laston.medication_monitoring_system.users.dto;

import jakarta.validation.constraints.NotBlank;

public record ForgotRequest(
        @NotBlank String username,
        String lastName
) {}
