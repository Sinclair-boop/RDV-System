package com.pkfrc.RDVSystem.services.businessLogic.implementations;

import com.pkfrc.RDVSystem.definitions.DTO.request.ServiceRequest;
import com.pkfrc.RDVSystem.definitions.DTO.request.ServiceUpdateRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.ServiceResponse;
import com.pkfrc.RDVSystem.exception.BusinessException;
import com.pkfrc.RDVSystem.models.Services;
import com.pkfrc.RDVSystem.models.repository.ServiceRepository;
import com.pkfrc.RDVSystem.services.businessLogic.interfaces.ServiceEntityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ServiceEntityServiceImpl implements ServiceEntityService {

    private final ServiceRepository serviceRepository;

    @Transactional
    @Override
    public ServiceResponse createService(ServiceRequest request) {
        serviceRepository.findByRef(request.ref())
                .ifPresent(s -> {
                    throw new BusinessException("Un service avec cette référence existe déjà.");
                });
        serviceRepository.findByNom(request.nom())
                .ifPresent(s -> {
                    throw new BusinessException("Un service avec ce nom existe déjà.");
                });
        Services service = Services.builder()
                .ref(request.ref())
                .nom(request.nom())
                .build();
        Services saved = serviceRepository.save(service);
        return new ServiceResponse(saved.getId(), saved.getRef(), saved.getNom());
    }
    @Override
    public List<ServiceResponse> getAllServices() {
        return serviceRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    public ServiceResponse getServiceById(UUID id) {
        Services service = serviceRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Service introuvable avec l'ID : " + id));
        return mapToResponse(service);
    }
    @Transactional
    @Override
    public ServiceResponse updateService(UUID id, ServiceUpdateRequest request) {
        Services service = serviceRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Service introuvable avec l'ID : " + id));
        serviceRepository.findByNom(request.nom())
                .ifPresent(existing -> {
                    if (!existing.getId().equals(id)) {
                        throw new BusinessException("Ce nom de service est déjà utilisé.");
                    }
                });

        service.setNom(request.nom());
        Services updated = serviceRepository.save(service);
        return mapToResponse(updated);
    }
    @Transactional
    @Override
    public void deleteService(UUID id) {
        if (!serviceRepository.existsById(id)) {
            throw new BusinessException("Impossible de supprimer : Service introuvable.");
        }
        serviceRepository.deleteById(id);
    }
    private ServiceResponse mapToResponse(Services service) {
        return new ServiceResponse(service.getId(), service.getRef(), service.getNom());
    }
}
