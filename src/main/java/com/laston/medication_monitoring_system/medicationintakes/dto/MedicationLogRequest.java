package com.laston.medication_monitoring_system.medicationintakes.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record MedicationLogRequest(
        @NotNull(message = "Patient ID is required") UUID patientId,
        @NotNull(message = "Medication ID is required") UUID medicationId,
        @NotNull(message = "Schedule ID is required") UUID scheduleId,
        String notes
) {}
