package com.laston.medication_monitoring_system.notifications.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record MessageRequest(
        @NotNull(message = "Conversation ID is required") UUID conversationId,
        @NotNull(message = "Sender ID is required") UUID senderId,
        @NotNull(message = "Receiver ID is required") UUID receiverId,
        @NotBlank(message = "Message content cannot be blank") String content
) {}
