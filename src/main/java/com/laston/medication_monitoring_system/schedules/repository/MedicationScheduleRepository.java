package com.laston.medication_monitoring_system.schedules.repository;

import com.laston.medication_monitoring_system.schedules.entity.MedicationSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.UUID;

@Repository
public interface MedicationScheduleRepository extends JpaRepository<MedicationSchedule, UUID> {
    List<MedicationSchedule> findByMedicationId(UUID medicationId);
}
