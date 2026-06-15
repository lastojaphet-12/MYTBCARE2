package com.laston.medication_monitoring_system.prescriptions.dto;

import java.time.LocalDate;
import java.util.UUID;

public record PrescriptionResponse(
        UUID id,
        String dosage,
        LocalDate startDate,
        LocalDate endDate,
        String frequency,
        UUID medicationId,
        UUID patientId,
        UUID providerId
) {}
