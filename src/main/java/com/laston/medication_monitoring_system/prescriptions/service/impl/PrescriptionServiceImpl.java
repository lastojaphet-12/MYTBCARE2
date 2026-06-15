package com.laston.medication_monitoring_system.prescriptions.service.impl;

import com.laston.medication_monitoring_system.prescriptions.dto.PrescriptionRequest;
import com.laston.medication_monitoring_system.prescriptions.dto.PrescriptionResponse;
import com.laston.medication_monitoring_system.prescriptions.entity.Prescription;
import com.laston.medication_monitoring_system.prescriptions.mapper.PrescriptionMapper;
import com.laston.medication_monitoring_system.prescriptions.repository.PrescriptionRepository;
import com.laston.medication_monitoring_system.prescriptions.service.PrescriptionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class PrescriptionServiceImpl implements PrescriptionService {

    private final PrescriptionRepository prescriptionRepository;
    private final PrescriptionMapper prescriptionMapper;

    public PrescriptionServiceImpl(PrescriptionRepository prescriptionRepository, PrescriptionMapper prescriptionMapper) {
        this.prescriptionRepository = prescriptionRepository;
        this.prescriptionMapper = prescriptionMapper;
    }

    @Override
    public PrescriptionResponse createPrescription(PrescriptionRequest request) {
        Prescription prescription = prescriptionMapper.toEntity(request);
        return prescriptionMapper.toDto(prescriptionRepository.save(prescription));
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrescriptionResponse> getPrescriptionsByPatient(UUID patientId) {
        return prescriptionRepository.findByPatientId(patientId)
                .stream()
                .map(prescriptionMapper::toDto)
                .collect(Collectors.toList());
    }
}
