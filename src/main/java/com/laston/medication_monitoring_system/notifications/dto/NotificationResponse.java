package com.laston.medication_monitoring_system.notifications.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record NotificationResponse(
        UUID id,
        LocalDateTime createdAt,
        String message,
        boolean read,
        UUID userId,
        UUID userUserId
) {}
