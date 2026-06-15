package com.laston.medication_monitoring_system.symptoms.service;

import com.laston.medication_monitoring_system.symptoms.dto.SymptomRequest;
import com.laston.medication_monitoring_system.symptoms.dto.SymptomResponse;
import java.util.List;
import java.util.UUID;

public interface SymptomService {
    SymptomResponse logSymptom(SymptomRequest request);
    List<SymptomResponse> getPatientSymptomHistory(UUID patientId);
}
