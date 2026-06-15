package com.laston.medication_monitoring_system.providers.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Setter
@Getter
public class ProviderRequest {

    // Getters and Setters
    @NotNull(message = "Provider ID is required.")
    private UUID providerId;

    @NotBlank(message = "First name cannot be empty.")
    private String firstName;

    @NotBlank(message = "Last name cannot be empty.")
    private String lastName;

    private String phone;

    @NotBlank(message = "Facility name is required.")
    private String facilityName;

    @NotBlank(message = "License number is required.")
    private String licenseNumber;

    private String profession;
    private String specialization;

    @NotNull(message = "Associated user ID is required.")
    private UUID userId;

    public ProviderRequest() {}

    public ProviderRequest(UUID providerId, String firstName, String lastName, String phone,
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

}
