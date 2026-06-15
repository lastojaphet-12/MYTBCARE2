package com.laston.medication_monitoring_system.notifications.controller;

import com.laston.medication_monitoring_system.notifications.dto.ConversationResponse;
import com.laston.medication_monitoring_system.notifications.dto.MessageRequest;
import com.laston.medication_monitoring_system.notifications.dto.MessageResponse;
import com.laston.medication_monitoring_system.notifications.service.MessageService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class MessageController {

    private final MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    // =========================
    // SEND MESSAGE
    // =========================
    @PostMapping("/messages")
    public ResponseEntity<MessageResponse> sendMessage(
            @Valid @RequestBody MessageRequest request
    ) {
        return new ResponseEntity<>(
                messageService.sendMessage(request),
                HttpStatus.CREATED
        );
    }

    // =========================
    // GET CONVERSATION MESSAGES
    // =========================
    @GetMapping("/messages/{conversationId}")
    public ResponseEntity<List<MessageResponse>> getConversationHistory(
            @PathVariable UUID conversationId
    ) {
        return ResponseEntity.ok(
                messageService.getConversationHistory(conversationId)
        );
    }

    // =========================
    // GET USER CONVERSATIONS
    // =========================
    @GetMapping("/conversations")
    public ResponseEntity<List<ConversationResponse>> getConversations(
            @RequestParam UUID userId
    ) {
        return ResponseEntity.ok(
                messageService.getActiveConversations(userId)
        );
    }

    // =========================
    // SAFE FALLBACK (PREVENT 405 CONFUSION)
    // =========================
    @GetMapping("/messages")
    public ResponseEntity<String> messagesBase() {
        return ResponseEntity.ok(
                "Use /messages/{conversationId} or POST /messages"
        );
    }
}