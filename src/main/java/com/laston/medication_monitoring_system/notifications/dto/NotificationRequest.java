package com.laston.medication_monitoring_system.notifications.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record NotificationRequest(
        @NotBlank(message = "Message content is required") String message,
        @NotNull(message = "User ID is required") UUID userId,
        UUID userUserId
) {}
