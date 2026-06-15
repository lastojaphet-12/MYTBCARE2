package com.laston.medication_monitoring_system.notifications.service.impl;

import com.laston.medication_monitoring_system.notifications.dto.ConversationResponse;
import com.laston.medication_monitoring_system.notifications.dto.MessageRequest;
import com.laston.medication_monitoring_system.notifications.dto.MessageResponse;
import com.laston.medication_monitoring_system.notifications.entity.Message;
import com.laston.medication_monitoring_system.notifications.mapper.MessageMapper;
import com.laston.medication_monitoring_system.notifications.repository.MessageRepository;
import com.laston.medication_monitoring_system.notifications.service.MessageService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepository;
    private final MessageMapper messageMapper;

    public MessageServiceImpl(MessageRepository messageRepository, MessageMapper messageMapper) {
        this.messageRepository = messageRepository;
        this.messageMapper = messageMapper;
    }

    @Override
    public MessageResponse sendMessage(MessageRequest request) {
        Message message = messageMapper.toEntity(request);
        return messageMapper.toDto(messageRepository.save(message));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MessageResponse> getConversationHistory(UUID conversationId) {
        return messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId)
                .stream()
                .map(messageMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void markConversationAsRead(UUID conversationId, UUID receiverId) {
        List<Message> unread = messageRepository.findByConversationIdOrderByCreatedAtAsc(conversationId)
                .stream()
                .filter(msg -> msg.getReceiverId().equals(receiverId) && !msg.isRead())
                .peek(msg -> msg.setRead(true))
                .collect(Collectors.toList());
        messageRepository.saveAll(unread);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ConversationResponse> getActiveConversations(UUID userId) {
        List<Message> allUserMessages = messageRepository.findAll().stream()
                .filter(msg -> msg.getSenderId().equals(userId) || msg.getReceiverId().equals(userId))
                .toList();

        return allUserMessages.stream()
                .collect(Collectors.groupingBy(Message::getConversationId))
                .entrySet().stream()
                .map(entry -> {
                    UUID convId = entry.getKey();
                    List<Message> group = entry.getValue();
                    Message lastMsg = group.getLast();

                    UUID alternateParticipant = lastMsg.getSenderId().equals(userId) ?
                            lastMsg.getReceiverId() : lastMsg.getSenderId();

                    long unreadCount = group.stream()
                            .filter(m -> m.getReceiverId().equals(userId) && !m.isRead())
                            .count();

                    return new ConversationResponse(
                            convId,
                            alternateParticipant,
                            lastMsg.getContent(),
                            lastMsg.getCreatedAt(),
                            unreadCount
                    );
                })
                .collect(Collectors.toList());
    }
}
