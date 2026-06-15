package com.laston.medication_monitoring_system.medications.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "medications")
public class Medication {

    // Getters and Setters
    @Id
    @Column(name = "medication_id", nullable = false, updatable = false)
    private UUID medicationId;

    @Column(name = "medication_name", nullable = false)
    private String medicationName;

    @Column(nullable = false)
    private String dosage;

    private String instructions;
    private String route;

    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    @Column(nullable = false)
    private String status = "ACTIVE";

    @Column(name = "patient_id", nullable = false)
    private UUID patientId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Medication() {}

    public Medication(UUID medicationId, String medicationName, String dosage, String instructions,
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

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}
