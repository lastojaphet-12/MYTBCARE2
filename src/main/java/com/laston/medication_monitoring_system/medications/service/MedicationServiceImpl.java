package com.laston.medication_monitoring_system.medications.service;

import com.laston.medication_monitoring_system.medications.dto.MedicationRequest;
import com.laston.medication_monitoring_system.medications.entity.Medication;
import com.laston.medication_monitoring_system.medications.repository.MedicationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class MedicationServiceImpl implements MedicationService {

    private final MedicationRepository medicationRepository;

    public MedicationServiceImpl(MedicationRepository medicationRepository) {
        this.medicationRepository = medicationRepository;
    }

    @Override
    public Medication addMedication(MedicationRequest request) {
        Medication medication = new Medication(
                request.getMedicationId(),
                request.getMedicationName(),
                request.getDosage(),
                request.getInstructions(),
                request.getRoute(),
                request.getStartDate(),
                request.getEndDate(),
                request.getStatus(),
                request.getPatientId()
        );
        return medicationRepository.save(medication);
    }

    @Override
    public Medication getMedicationById(UUID id) {
        return medicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medication assignment not found for ID: " + id));
    }

    @Override
    public List<Medication> getAllMedications() {
        return medicationRepository.findAll();
    }

    @Override
    public List<Medication> getMedicationsByPatientId(UUID patientId) {
        return medicationRepository.findByPatientId(patientId);
    }

    @Override
    public Medication updateMedication(UUID id, MedicationRequest request) {
        Medication medication = getMedicationById(id);

        medication.setMedicationName(request.getMedicationName());
        medication.setDosage(request.getDosage());
        medication.setInstructions(request.getInstructions());
        medication.setRoute(request.getRoute());
        medication.setStartDate(request.getStartDate());
        medication.setEndDate(request.getEndDate());
        medication.setStatus(request.getStatus());
        medication.setPatientId(request.getPatientId());

        return medicationRepository.save(medication);
    }

    @Override
    public void deleteMedication(UUID id) {
        Medication medication = getMedicationById(id);
        medicationRepository.delete(medication);
    }
}
