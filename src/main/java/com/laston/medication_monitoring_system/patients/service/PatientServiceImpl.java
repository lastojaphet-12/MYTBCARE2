package com.laston.medication_monitoring_system.patients.service;

import com.laston.medication_monitoring_system.patients.dto.PatientRequest;
import com.laston.medication_monitoring_system.patients.entity.Patient;
import com.laston.medication_monitoring_system.patients.repository.PatientRepository;
import com.laston.medication_monitoring_system.users.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;
    private final UserRepository userRepository;

    public PatientServiceImpl(
            PatientRepository patientRepository,
            UserRepository userRepository
    ) {
        this.patientRepository = patientRepository;
        this.userRepository = userRepository;
    }

    // ========================= CREATE PATIENT =========================
    @Override
    @Transactional
    public Patient createPatient(PatientRequest request) {

        UUID userId = request.getUserId();

        // ✅ SAFE VALIDATION (prevents null pointer + DB crash)
        if (userId == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "userId is required to create a patient"
            );
        }

        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "User not found for userId: " + userId
            );
        }



        Patient patient = new Patient(
                request.getPatientId(),
                request.getMedicalRecordNumber(),
                request.getFirstName(),
                request.getLastName(),
                request.getDateOfBirth(),
                request.getGender(),
                request.getAddress(),
                request.getEmergencyContactName(),
                request.getEmergencyContactPhone(),
                request.getProfilePhoto(),
                userId
        );

        return patientRepository.save(patient);
    }

    // ========================= GET BY ID =========================
    @Override
    @Transactional(readOnly = true)
    public Patient getPatientById(UUID id) {
        return patientRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Patient not found: " + id
                        )
                );
    }

    // ========================= GET ALL =========================
    @Override
    @Transactional(readOnly = true)
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // ========================= UPDATE PATIENT =========================

    @Override
    @Transactional
    public Patient updatePatient(UUID id, PatientRequest request) {

        Patient patient = getPatientById(id);

        if (request.getUserId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "userId is required"
            );
        }

        if (!userRepository.existsById(request.getUserId())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid userId"
            );
        }

        patient.setMedicalRecordNumber(request.getMedicalRecordNumber());
        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setGender(request.getGender());
        patient.setAddress(request.getAddress());
        patient.setEmergencyContactName(request.getEmergencyContactName());
        patient.setEmergencyContactPhone(request.getEmergencyContactPhone());
        patient.setProfilePhoto(request.getProfilePhoto());
        patient.setUserId(request.getUserId());

        return patientRepository.save(patient);
    }
    // ========================= DELETE =========================
    @Override
    @Transactional
    public void deletePatient(UUID id) {
        Patient patient = getPatientById(id);
        patientRepository.delete(patient);
    }
}