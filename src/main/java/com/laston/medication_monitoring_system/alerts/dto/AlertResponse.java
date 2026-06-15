package com.laston.medication_monitoring_system.alerts.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record AlertResponse(
        UUID id,
        UUID patientId,
        String type,
        String message,
        String status,
        LocalDateTime createdAt,
        LocalDateTime acknowledgedAt,
        LocalDateTime resolvedAt
) {}
