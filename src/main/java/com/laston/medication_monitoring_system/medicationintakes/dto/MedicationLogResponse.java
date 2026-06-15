package com.laston.medication_monitoring_system.medicationintakes.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record MedicationLogResponse(
        UUID id,
        String logId,
        UUID patientId,
        UUID medicationId,
        UUID scheduleId,
        String status,
        boolean taken,
        LocalDateTime takenAt,
        String notes,
        LocalDateTime loggedAt
) {}
