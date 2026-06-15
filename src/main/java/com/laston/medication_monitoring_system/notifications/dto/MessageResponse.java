package com.laston.medication_monitoring_system.notifications.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record MessageResponse(
        UUID id,
        UUID conversationId,
        UUID senderId,
        UUID receiverId,
        String content,
        LocalDateTime createdAt,
        boolean read
) {}
