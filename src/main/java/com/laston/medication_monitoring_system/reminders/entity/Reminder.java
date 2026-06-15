package com.laston.medication_monitoring_system.reminders.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "reminders")
public class Reminder {

    // Getters and Setters
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(name = "reminder_time", nullable = false)
    private LocalTime reminderTime;

    @Column(nullable = false)
    private boolean sent;

    @Column(name = "prescription_id", nullable = false)
    private UUID prescriptionId;

}
