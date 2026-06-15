package com.laston.medication_monitoring_system.prescriptions.mapper;

import com.laston.medication_monitoring_system.prescriptions.dto.PrescriptionRequest;
import com.laston.medication_monitoring_system.prescriptions.dto.PrescriptionResponse;
import com.laston.medication_monitoring_system.prescriptions.entity.Prescription;
import org.springframework.stereotype.Component;

@Component
public class PrescriptionMapper {

    public Prescription toEntity(PrescriptionRequest request) {
        if (request == null) return null;
        Prescription entity = new Prescription();
        entity.setDosage(request.dosage());
        entity.setStartDate(request.startDate());
        entity.setEndDate(request.endDate());
        entity.setFrequency(request.frequency());
        entity.setMedicationId(request.medicationId());
        entity.setPatientId(request.patientId());
        entity.setProviderId(request.providerId());
        return entity;
    }

    public PrescriptionResponse toDto(Prescription entity) {
        if (entity == null) return null;
        return new PrescriptionResponse(
                entity.getId(),
                entity.getDosage(),
                entity.getStartDate(),
                entity.getEndDate(),
                entity.getFrequency(),
                entity.getMedicationId(),
                entity.getPatientId(),
                entity.getProviderId()
        );
    }
}
