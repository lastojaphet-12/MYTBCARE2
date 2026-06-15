package com.laston.medication_monitoring_system.notifications.mapper;

import com.laston.medication_monitoring_system.notifications.dto.NotificationRequest;
import com.laston.medication_monitoring_system.notifications.dto.NotificationResponse;
import com.laston.medication_monitoring_system.notifications.entity.Notification;
import org.springframework.stereotype.Component;

@Component
public class NotificationMapper {

    public Notification toEntity(NotificationRequest request) {
        if (request == null) return null;
        Notification entity = new Notification();
        entity.setMessage(request.message());
        entity.setUserId(request.userId());
        entity.setUserUserId(request.userUserId());
        return entity;
    }

    public NotificationResponse toDto(Notification entity) {
        if (entity == null) return null;
        return new NotificationResponse(
                entity.getId(),
                entity.getCreatedAt(),
                entity.getMessage(),
                entity.isRead(),
                entity.getUserId(),
                entity.getUserUserId()
        );
    }
}
