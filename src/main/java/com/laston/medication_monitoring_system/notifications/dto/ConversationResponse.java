package com.laston.medication_monitoring_system.notifications.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ConversationResponse(
        UUID conversationId,
        UUID participantId,
        String lastMessageContent,
        LocalDateTime lastMessageAt,
        long unreadCount
) {}
