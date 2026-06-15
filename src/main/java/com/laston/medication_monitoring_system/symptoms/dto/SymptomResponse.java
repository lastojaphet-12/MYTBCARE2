package com.laston.medication_monitoring_system.symptoms.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record SymptomResponse(
        UUID id,
        UUID patientId,
        String description,
        String severityLevel,
        LocalDateTime loggedAt
) {}
