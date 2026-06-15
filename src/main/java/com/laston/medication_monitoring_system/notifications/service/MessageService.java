package com.laston.medication_monitoring_system.notifications.service;

import com.laston.medication_monitoring_system.notifications.dto.ConversationResponse;
import com.laston.medication_monitoring_system.notifications.dto.MessageRequest;
import com.laston.medication_monitoring_system.notifications.dto.MessageResponse;
import java.util.List;
import java.util.UUID;

public interface MessageService {
    MessageResponse sendMessage(MessageRequest request);
    List<MessageResponse> getConversationHistory(UUID conversationId);
    void markConversationAsRead(UUID conversationId, UUID receiverId);
    List<ConversationResponse> getActiveConversations(UUID userId);
}
