package com.laston.medication_monitoring_system.medicationintakes.repository;

import com.laston.medication_monitoring_system.medicationintakes.entity.MedicationLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MedicationLogRepository extends JpaRepository<MedicationLog, UUID> {
    List<MedicationLog> findByPatientIdOrderByLoggedAtDesc(UUID patientId);
}
