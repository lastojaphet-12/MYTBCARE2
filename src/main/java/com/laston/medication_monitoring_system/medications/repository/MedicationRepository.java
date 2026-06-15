package com.laston.medication_monitoring_system.medications.repository;

import com.laston.medication_monitoring_system.medications.entity.Medication;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface MedicationRepository extends JpaRepository<Medication, UUID> {
    List<Medication> findByPatientId(UUID patientId);
}
