package com.laston.medication_monitoring_system.medicationintakes.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Entity
@Table(name = "medication_logs")
public class MedicationLog {

    // Getters and Setters
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Setter
    @Column(name = "log_id")
    private String logId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @Setter
    @Column(name = "logged_at")
    private LocalDateTime loggedAt;

    @Setter
    @Column(columnDefinition = "TEXT")
    private String notes;

    @Setter
    @Column(nullable = false)
    private String status;

    @Setter
    @Column(name = "medication_id")
    private UUID medicationId;

    @Setter
    @Column(name = "patient_id")
    private UUID patientId;

    @Setter
    @Column(name = "schedule_schedule_id")
    private UUID scheduleId;

    @Setter
    private boolean taken;

    @Setter
    @Column(name = "taken_at")
    private LocalDateTime takenAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.loggedAt = LocalDateTime.now();
        if (this.logId == null) {
            this.logId = "LOG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}
