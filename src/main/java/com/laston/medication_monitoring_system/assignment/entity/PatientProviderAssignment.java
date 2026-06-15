package com.laston.medication_monitoring_system.assignment.entity; // Aligned with the destination mapping package

// FIXED IMPORT: Changed from singular .patient. to plural .patients.
import com.laston.medication_monitoring_system.patients.entity.Patient;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "patient_provider_assignments")
public class PatientProviderAssignment {

    // Explicit Getters and Setters
    @Id
    @Column(name = "assignment_id", nullable = false, updatable = false)
    private UUID assignmentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient; // Successfully links to your pluralized Patient entity class

    @Column(name = "provider_id", nullable = false)
    private UUID providerId;

    @Column(nullable = false)
    private String status = "ACTIVE"; // ACTIVE, INACTIVE

    @Column(name = "assigned_at", nullable = false, updatable = false)
    private LocalDateTime assignedAt;

    @Column(name = "unassigned_at")
    private LocalDateTime unassignedAt;

    // Standard Constructors
    public PatientProviderAssignment() {}

    public PatientProviderAssignment(UUID assignmentId, Patient patient, UUID providerId, String status, LocalDateTime assignedAt) {
        this.assignmentId = assignmentId;
        this.patient = patient;
        this.providerId = providerId;
        this.status = status;
        this.assignedAt = assignedAt;
    }

    @PrePersist
    protected void onCreate() {
        this.assignedAt = LocalDateTime.now();
        if (this.assignmentId == null) {
            this.assignmentId = UUID.randomUUID();
        }
    }

}
