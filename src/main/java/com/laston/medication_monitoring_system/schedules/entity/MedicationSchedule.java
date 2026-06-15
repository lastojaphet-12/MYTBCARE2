package com.laston.medication_monitoring_system.schedules.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.UUID;

@Getter
@Entity
@Table(name = "medication_schedules")
public class MedicationSchedule {

    // Getters and Setters
    @Setter
    @Id
    @Column(name = "schedule_id", nullable = false, updatable = false)
    private UUID scheduleId;

    @Column(name = "id", insertable = false, updatable = false)
    private Long id;

    @Setter
    @Column(name = "scheduled_time", nullable = false)
    private LocalTime scheduledTime;

    @Setter
    @Column(nullable = false)
    private String frequency;

    @Setter
    @Column(name = "days_of_week")
    private String daysOfWeek;

    @Setter
    @Column(name = "reminder_enabled", nullable = false)
    private boolean reminderEnabled = true;

    @Setter
    @Column(name = "medication_id", nullable = false)
    private UUID medicationId;

    @Setter
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Setter
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public MedicationSchedule() {}

    public MedicationSchedule(UUID scheduleId, LocalTime scheduledTime, String frequency,
                              String daysOfWeek, boolean reminderEnabled, UUID medicationId) {
        this.scheduleId = scheduleId;
        this.scheduledTime = scheduledTime;
        this.frequency = frequency;
        this.daysOfWeek = daysOfWeek;
        this.reminderEnabled = reminderEnabled;
        this.medicationId = medicationId;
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
