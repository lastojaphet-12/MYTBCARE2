package com.laston.medication_monitoring_system.prescriptions.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record PrescriptionRequest(
        @NotBlank(message = "Dosage is required") String dosage,
        @NotNull(message = "Start date is required") LocalDate startDate,
        @NotNull(message = "End date is required") LocalDate endDate,
        @NotBlank(message = "Frequency is required") String frequency,
        @NotNull(message = "Medication ID is required") UUID medicationId,
        @NotNull(message = "Patient ID is required") UUID patientId,
        @NotNull(message = "Provider ID is required") UUID providerId
) {}
