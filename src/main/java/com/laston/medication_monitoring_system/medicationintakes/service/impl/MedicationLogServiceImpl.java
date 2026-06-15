package com.laston.medication_monitoring_system.medicationintakes.service.impl;

import com.laston.medication_monitoring_system.medicationintakes.dto.MedicationLogRequest;
import com.laston.medication_monitoring_system.medicationintakes.dto.MedicationLogResponse;
import com.laston.medication_monitoring_system.medicationintakes.entity.MedicationLog;
import com.laston.medication_monitoring_system.medicationintakes.mapper.MedicationLogMapper;
import com.laston.medication_monitoring_system.medicationintakes.repository.MedicationLogRepository;
import com.laston.medication_monitoring_system.medicationintakes.service.MedicationLogService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class MedicationLogServiceImpl implements MedicationLogService {

    private final MedicationLogRepository logRepository;
    private final MedicationLogMapper logMapper;

    public MedicationLogServiceImpl(MedicationLogRepository logRepository, MedicationLogMapper logMapper) {
        this.logRepository = logRepository;
        this.logMapper = logMapper;
    }

    @Override
    public MedicationLogResponse logTaken(MedicationLogRequest request) {
        MedicationLog log = logMapper.toEntity(request);
        log.setStatus("TAKEN");
        log.setTaken(true);
        log.setTakenAt(LocalDateTime.now());

        return logMapper.toDto(logRepository.save(log));
    }

    @Override
    public MedicationLogResponse logMissed(MedicationLogRequest request) {
        MedicationLog log = logMapper.toEntity(request);
        log.setStatus("MISSED");
        log.setTaken(false);
        log.setTakenAt(null);

        return logMapper.toDto(logRepository.save(log));
    }

    @Override
    @Transactional(readOnly = true)
    public List<MedicationLogResponse> getPatientLogHistory(UUID patientId) {
        return logRepository.findByPatientIdOrderByLoggedAtDesc(patientId)
                .stream()
                .map(logMapper::toDto)
                .collect(Collectors.toList());
    }
}
