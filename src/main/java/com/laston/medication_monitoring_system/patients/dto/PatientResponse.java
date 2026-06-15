package com.laston.medication_monitoring_system.patients.dto;

import lombok.Builder;
import lombok.Data;
import java.util.UUID;

@Data
@Builder
public class PatientResponse {
    private UUID id;
    private String firstName;
    private String lastName;
    private String dateOfBirth;
    private String gender;
    private String medicalRecordNumber;
    private String address;
    private String emergencyContactName;
    private String emergencyContactPhone;
}