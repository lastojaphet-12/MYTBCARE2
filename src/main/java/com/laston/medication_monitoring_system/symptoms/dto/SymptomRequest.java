package com.laston.medication_monitoring_system.symptoms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record SymptomRequest(
        @NotNull(message = "Patient ID is required") UUID patientId,
        @NotBlank(message = "Symptom description is required") String description,
        @NotBlank(message = "Severity level is required") String severityLevel
) {}
