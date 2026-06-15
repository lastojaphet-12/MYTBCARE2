package com.laston.medication_monitoring_system.patients.service;

import com.laston.medication_monitoring_system.patients.dto.PatientRequest;
import com.laston.medication_monitoring_system.patients.entity.Patient;
import java.util.List;
import java.util.UUID;

/**
 * Service interface for managing patient clinical records.
 * Handles business logic and orchestration of patient-related operations.
 */
public interface PatientService {

    /**
     * Registers a new patient in the system.
     * @param request Data transfer object containing patient details.
     * @return The created patient record.
     */
    Patient createPatient(PatientRequest request);

    /**
     * Retrieves a specific patient by their unique identifier.
     * @param id The UUID of the patient.
     * @return The requested patient.
     */
    Patient getPatientById(UUID id);

    /**
     * Fetches all registered patients.
     * @return A list of all patients in the system.
     */
    List<Patient> getAllPatients();

    /**
     * Updates an existing patient's details.
     * @param id The UUID of the patient to update.
     * @param request Data transfer object with updated information.
     * @return The updated patient entity.
     */
    Patient updatePatient(UUID id, PatientRequest request);

    /**
     * Removes a patient record from the system.
     * @param id The UUID of the patient to delete.
     */
    void deletePatient(UUID id);
}