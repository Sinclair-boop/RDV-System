package com.pkfrc.RDVSystem.controller.implementations;

import com.pkfrc.RDVSystem.utils.MainResponse;
import com.pkfrc.RDVSystem.controller.interfaces.RdvManagementController;
import com.pkfrc.RDVSystem.definitions.DTO.request.RdvRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.ApiResponseDto;
import com.pkfrc.RDVSystem.services.businessLogic.interfaces.RdvService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.RestController;
import com.pkfrc.RDVSystem.definitions.DTO.request.RdvUpdateRequest;


@RestController
@RequiredArgsConstructor
public class RdvManagementControllerImpl implements RdvManagementController {

    private final RdvService rdvService;

    @Override
    public ResponseEntity<ApiResponseDto> createRdv(RdvRequest request) {
        try {
            return MainResponse.responseCreated(rdvService.createRdv(request));
        } catch (Exception e) {
            return MainResponse.responseInternalServerError(e.getMessage());
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto> getRdvByRef(String refRdv) {
        try {
            return MainResponse.responseOk(rdvService.getRdvByRef(refRdv));
        } catch (Exception e) {
            return MainResponse.responseInternalServerError(e.getMessage());
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto> getAllRdvs() {
        try {
            return MainResponse.responseOk(rdvService.getAllRdvs());
        } catch (Exception e) {
            return MainResponse.responseInternalServerError(e.getMessage());
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto> updateRdv(RdvUpdateRequest request) {
        try {
            return MainResponse.responseOk(rdvService.updateRdv(request));
        } catch (ObjectOptimisticLockingFailureException e) {
            return MainResponse.responseConfict("Conflit d'accès : Ce rendez-vous a été modifié en parallèle.");
        } catch (Exception e) {
            return MainResponse.responseInternalServerError(e.getMessage());
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto> cancelRdv(String refRdv, Long version) {
        try {
            rdvService.cancelRdv(refRdv, version);
            return MainResponse.responseOk(true,"Rendez-vous annulé avec succès.");
        } catch (Exception e) {
            return MainResponse.responseInternalServerError(e.getMessage());
        }
    }
}

