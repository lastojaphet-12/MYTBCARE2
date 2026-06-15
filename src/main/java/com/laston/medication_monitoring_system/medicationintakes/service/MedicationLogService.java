package com.laston.medication_monitoring_system.medicationintakes.service;

import com.laston.medication_monitoring_system.medicationintakes.dto.MedicationLogRequest;
import com.laston.medication_monitoring_system.medicationintakes.dto.MedicationLogResponse;
import java.util.List;
import java.util.UUID;

public interface MedicationLogService {
    MedicationLogResponse logTaken(MedicationLogRequest request);
    MedicationLogResponse logMissed(MedicationLogRequest request);
    List<MedicationLogResponse> getPatientLogHistory(UUID patientId);
}
