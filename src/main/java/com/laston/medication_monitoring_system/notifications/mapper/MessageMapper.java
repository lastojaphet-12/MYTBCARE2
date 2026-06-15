package com.laston.medication_monitoring_system.notifications.mapper;

import com.laston.medication_monitoring_system.notifications.dto.MessageRequest;
import com.laston.medication_monitoring_system.notifications.dto.MessageResponse;
import com.laston.medication_monitoring_system.notifications.entity.Message;
import org.springframework.stereotype.Component;

@Component
public class MessageMapper {

    public Message toEntity(MessageRequest request) {
        if (request == null) return null;
        Message entity = new Message();
        entity.setConversationId(request.conversationId());
        entity.setSenderId(request.senderId());
        entity.setReceiverId(request.receiverId());
        entity.setContent(request.content());
        return entity;
    }

    public MessageResponse toDto(Message entity) {
        if (entity == null) return null;
        return new MessageResponse(
                entity.getId(),
                entity.getConversationId(),
                entity.getSenderId(),
                entity.getReceiverId(),
                entity.getContent(),
                entity.getCreatedAt(),
                entity.isRead()
        );
    }
}
