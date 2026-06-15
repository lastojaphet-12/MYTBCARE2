package com.laston.medication_monitoring_system.users.dto;

import jakarta.validation.constraints.NotBlank;

public record ResetRequest(
        @NotBlank String username,
        String lastName,
        @NotBlank String token,
        @NotBlank String newPassword,
        @NotBlank String confirmPassword
) {}
