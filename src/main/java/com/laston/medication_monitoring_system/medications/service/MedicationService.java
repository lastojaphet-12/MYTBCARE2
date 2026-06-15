package com.laston.medication_monitoring_system.medications.service;

import com.laston.medication_monitoring_system.medications.dto.MedicationRequest;
import com.laston.medication_monitoring_system.medications.entity.Medication;
import java.util.List;
import java.util.UUID;

public interface MedicationService {
    Medication addMedication(MedicationRequest request);
    Medication getMedicationById(UUID id);
    List<Medication> getAllMedications();
    List<Medication> getMedicationsByPatientId(UUID patientId);
    Medication updateMedication(UUID id, MedicationRequest request);
    void deleteMedication(UUID id);
}
