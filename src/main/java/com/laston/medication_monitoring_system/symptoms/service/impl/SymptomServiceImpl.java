package com.laston.medication_monitoring_system.symptoms.service.impl;

import com.laston.medication_monitoring_system.symptoms.dto.SymptomRequest;
import com.laston.medication_monitoring_system.symptoms.dto.SymptomResponse;
import com.laston.medication_monitoring_system.symptoms.entity.SymptomLog;
import com.laston.medication_monitoring_system.symptoms.mapper.SymptomMapper;
import com.laston.medication_monitoring_system.symptoms.repository.SymptomRepository;
import com.laston.medication_monitoring_system.symptoms.service.SymptomService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
public class SymptomServiceImpl implements SymptomService {

    private final SymptomRepository symptomRepository;
    private final SymptomMapper symptomMapper;

    public SymptomServiceImpl(SymptomRepository symptomRepository, SymptomMapper symptomMapper) {
        this.symptomRepository = symptomRepository;
        this.symptomMapper = symptomMapper;
    }

    @Override
    public SymptomResponse logSymptom(SymptomRequest request) {
        SymptomLog symptomLog = symptomMapper.toEntity(request);
        return symptomMapper.toDto(symptomRepository.save(symptomLog));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SymptomResponse> getPatientSymptomHistory(UUID patientId) {
        return symptomRepository.findByPatientIdOrderByLoggedAtDesc(patientId)
                .stream()
                .map(symptomMapper::toDto)
                .collect(Collectors.toList());
    }
}
