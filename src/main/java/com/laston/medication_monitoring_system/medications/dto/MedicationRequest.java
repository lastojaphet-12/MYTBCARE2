package com.laston.medication_monitoring_system.medications.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Setter
@Getter
public class MedicationRequest {

    // Getters and Setters
    @NotNull(message = "Medication ID is required.")
    private UUID medicationId;

    @NotBlank(message = "Medication name is required.")
    private String medicationName;

    @NotBlank(message = "Dosage information is required.")
    private String dosage;

    private String instructions;
    private String route;

    @NotNull(message = "Start date is required.")
    private LocalDate startDate;

    private LocalDate endDate;

    @NotBlank(message = "Status is required.")
    private String status;

    @NotNull(message = "Patient ID association is required.")
    private UUID patientId;

    public MedicationRequest() {}

    public MedicationRequest(UUID medicationId, String medicationName, String dosage, String instructions,
                             String route, LocalDate startDate, LocalDate endDate, String status, UUID patientId) {
        this.medicationId = medicationId;
        this.medicationName = medicationName;
        this.dosage = dosage;
        this.instructions = instructions;
        this.route = route;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.patientId = patientId;
    }

}
