package com.laston.medication_monitoring_system.providers.repository;

import com.laston.medication_monitoring_system.providers.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface ProviderRepository extends JpaRepository<Provider, UUID> {
    // Correct repository signature inherits standard JPA database hooks
}
