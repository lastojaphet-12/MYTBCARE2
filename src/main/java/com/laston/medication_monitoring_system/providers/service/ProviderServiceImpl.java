package com.laston.medication_monitoring_system.providers.service;

import com.laston.medication_monitoring_system.providers.dto.ProviderRequest;
import com.laston.medication_monitoring_system.providers.entity.Provider;
import com.laston.medication_monitoring_system.providers.repository.ProviderRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

@Service
public class ProviderServiceImpl implements ProviderService {

    private final ProviderRepository providerRepository;

    public ProviderServiceImpl(ProviderRepository providerRepository) {
        this.providerRepository = providerRepository;
    }

    @Override
    public Provider createProvider(ProviderRequest request) {
        Provider provider = new Provider(
                request.getProviderId(),
                request.getFirstName(),
                request.getLastName(),
                request.getPhone(),
                request.getFacilityName(),
                request.getLicenseNumber(),
                request.getProfession(),
                request.getSpecialization(),
                request.getUserId()
        );
        return providerRepository.save(provider);
    }

    @Override
    public Provider getProviderById(UUID id) {
        return providerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Healthcare Provider profile not found for ID: " + id));
    }

    @Override
    public List<Provider> getAllProviders() {
        return providerRepository.findAll();
    }

    @Override
    public Provider updateProvider(UUID id, ProviderRequest request) {
        Provider provider = getProviderById(id);

        provider.setFirstName(request.getFirstName());
        provider.setLastName(request.getLastName());
        provider.setPhone(request.getPhone());
        provider.setFacilityName(request.getFacilityName());
        provider.setLicenseNumber(request.getLicenseNumber());
        provider.setProfession(request.getProfession());
        provider.setSpecialization(request.getSpecialization());
        provider.setUserId(request.getUserId());

        return providerRepository.save(provider);
    }

    @Override
    public void deleteProvider(UUID id) {
        Provider provider = getProviderById(id);
        providerRepository.delete(provider);
    }
}
