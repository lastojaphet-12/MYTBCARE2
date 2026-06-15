package com.laston.medication_monitoring_system.symptoms.repository;

import com.laston.medication_monitoring_system.symptoms.entity.SymptomLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SymptomRepository extends JpaRepository<SymptomLog, UUID> {
    List<SymptomLog> findByPatientIdOrderByLoggedAtDesc(UUID patientId);
}
