package com.pkfrc.RDVSystem.controller.implementations;

import com.pkfrc.RDVSystem.controller.interfaces.ServiceController;
import com.pkfrc.RDVSystem.definitions.DTO.request.ServiceRequest;
import com.pkfrc.RDVSystem.definitions.DTO.request.ServiceUpdateRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.ServiceResponse;
import com.pkfrc.RDVSystem.services.businessLogic.interfaces.ServiceEntityService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
public class ServiceControllerImpl implements ServiceController {
    private final ServiceEntityService serviceEntityService;

    @PostMapping
    @Override
    public ResponseEntity<ServiceResponse> createService(@Valid @RequestBody ServiceRequest request) {
        ServiceResponse response = serviceEntityService.createService(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @Override
    public ResponseEntity<List<ServiceResponse>> getAllServices() {
        return ResponseEntity.ok(serviceEntityService.getAllServices());
    }
    @Override
    public ResponseEntity<ServiceResponse> getServiceById(@PathVariable UUID id) {
        return ResponseEntity.ok(serviceEntityService.getServiceById(id));
    }
    @Override
    public ResponseEntity<ServiceResponse> updateService(
            @PathVariable UUID id,
            @Valid @RequestBody ServiceUpdateRequest request) {
        return ResponseEntity.ok(serviceEntityService.updateService(id, request));
    }
    @Override
    public ResponseEntity<Void> deleteService(@PathVariable UUID id) {
        serviceEntityService.deleteService(id);
        return ResponseEntity.noContent().build();
    }
}
