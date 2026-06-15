package com.laston.medication_monitoring_system.patients.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Setter
@Getter
public class PatientRequest {

    // Explicit Getters and Setters
    // Removed @NotNull: React won't send an ID when creating a brand new patient.
    private UUID patientId;

    // ADDED: To catch the "MRN - 990" sent from the React frontend
    @NotBlank(message = "Medical Record Number (MRN) is required.")
    private String medicalRecordNumber;

    @NotBlank(message = "Patient first name entry is required.")
    private String firstName;

    @NotBlank(message = "Patient last name entry is required.")
    private String lastName;

    @NotNull(message = "Date of birth field is required.")
    @JsonFormat(pattern = "yyyy-MM-dd") // Formatting for React date string
    private LocalDate dateOfBirth;

    private String gender;
    private String address;
    private String emergencyContactName;
    private String emergencyContactPhone;
    private String profilePhoto;
    private UUID userId;

    public PatientRequest() {}

    public PatientRequest(UUID patientId, String medicalRecordNumber, String firstName, String lastName, LocalDate dateOfBirth,
                          String gender, String address, String emergencyContactName,
                          String emergencyContactPhone, String profilePhoto, UUID userId) {
        this.patientId = patientId;
        this.medicalRecordNumber = medicalRecordNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.address = address;
        this.emergencyContactName = emergencyContactName;
        this.emergencyContactPhone = emergencyContactPhone;
        this.profilePhoto = profilePhoto;
        this.userId = userId;
    }

}