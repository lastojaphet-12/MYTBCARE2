package com.laston.medication_monitoring_system.providers.service;

import com.laston.medication_monitoring_system.providers.dto.ProviderRequest;
import com.laston.medication_monitoring_system.providers.entity.Provider;
import java.util.List;
import java.util.UUID;

public interface ProviderService {
    Provider createProvider(ProviderRequest request);
    Provider getProviderById(UUID id);
    List<Provider> getAllProviders();
    Provider updateProvider(UUID id, ProviderRequest request);
    void deleteProvider(UUID id);
}
