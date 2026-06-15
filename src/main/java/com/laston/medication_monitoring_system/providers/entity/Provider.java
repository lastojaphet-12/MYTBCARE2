package com.laston.medication_monitoring_system.providers.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "providers")
public class Provider {

    // Getters and Setters
    @Id
    @Column(name = "provider_id", nullable = false, updatable = false)
    private UUID providerId;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    private String phone;

    @Column(name = "facility_name", nullable = false)
    private String facilityName;

    @Column(name = "license_number", nullable = false, unique = true)
    private String licenseNumber;

    private String profession;
    private String specialization;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public Provider() {}

    public Provider(UUID providerId, String firstName, String lastName, String phone,
                    String facilityName, String licenseNumber, String profession,
                    String specialization, UUID userId) {
        this.providerId = providerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.facilityName = facilityName;
        this.licenseNumber = licenseNumber;
        this.profession = profession;
        this.specialization = specialization;
        this.userId = userId;
    }

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.userId == null) {
            this.userId = this.providerId;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

}
