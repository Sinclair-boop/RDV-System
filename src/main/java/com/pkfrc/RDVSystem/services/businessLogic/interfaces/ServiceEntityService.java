package com.pkfrc.RDVSystem.services.businessLogic.interfaces;

import com.pkfrc.RDVSystem.definitions.DTO.request.ServiceRequest;
import com.pkfrc.RDVSystem.definitions.DTO.request.ServiceUpdateRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.ServiceResponse;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

public interface ServiceEntityService {
    @Transactional
    ServiceResponse createService(ServiceRequest request);

    List<ServiceResponse> getAllServices();

    ServiceResponse getServiceById(UUID id);

    @Transactional
    ServiceResponse updateService(UUID id, ServiceUpdateRequest request);

    @Transactional
    void deleteService(UUID id);
}
