package com.laston.medication_monitoring_system.notifications.service;

import com.laston.medication_monitoring_system.notifications.dto.NotificationRequest;
import com.laston.medication_monitoring_system.notifications.dto.NotificationResponse;
import java.util.List;
import java.util.UUID;

public interface NotificationService {
    NotificationResponse createNotification(NotificationRequest request);
    List<NotificationResponse> getUserNotifications(UUID userId);
    List<NotificationResponse> getUnreadUserNotifications(UUID userId);
    void markAsRead(UUID id);
}
