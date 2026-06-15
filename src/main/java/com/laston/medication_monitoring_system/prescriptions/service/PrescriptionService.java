package com.laston.medication_monitoring_system.prescriptions.service;

import com.laston.medication_monitoring_system.prescriptions.dto.PrescriptionRequest;
import com.laston.medication_monitoring_system.prescriptions.dto.PrescriptionResponse;
import java.util.List;
import java.util.UUID;

public interface PrescriptionService {
    PrescriptionResponse createPrescription(PrescriptionRequest request);
    List<PrescriptionResponse> getPrescriptionsByPatient(UUID patientId);
}
