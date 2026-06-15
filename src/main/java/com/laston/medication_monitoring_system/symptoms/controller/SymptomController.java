package com.laston.medication_monitoring_system.symptoms.controller;

import com.laston.medication_monitoring_system.symptoms.dto.SymptomRequest;
import com.laston.medication_monitoring_system.symptoms.dto.SymptomResponse;
import com.laston.medication_monitoring_system.symptoms.service.SymptomService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/symptoms")
public class SymptomController {

    private final SymptomService symptomService;

    public SymptomController(SymptomService symptomService) {
        this.symptomService = symptomService;
    }

    @PostMapping
    public ResponseEntity<SymptomResponse> logSymptom(@Valid @RequestBody SymptomRequest request) {
        return new ResponseEntity<>(symptomService.logSymptom(request), HttpStatus.CREATED);
    }

    @GetMapping("/history")
    public ResponseEntity<List<SymptomResponse>> getHistory(@RequestParam UUID patientId) {
        return ResponseEntity.ok(symptomService.getPatientSymptomHistory(patientId));
    }
}
