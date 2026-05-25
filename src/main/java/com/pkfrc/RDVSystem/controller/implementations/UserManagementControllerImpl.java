package com.pkfrc.RDVSystem.controller.implementations;

import com.pkfrc.RDVSystem.utils.MainResponse;
import com.pkfrc.RDVSystem.controller.interfaces.UserManagementController;
import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.ApiResponseDto;
import com.pkfrc.RDVSystem.services.businessLogic.implementations.UserInfoServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserManagementControllerImpl implements UserManagementController {
    private final UserInfoServiceImpl service;

    @Override
    public ResponseEntity<ApiResponseDto> getUserByEmail(String email) {
        try{
            return MainResponse.responseOk(service.getUserByEmail(email));
        } catch (Exception e) {
            return MainResponse.responseInternalServerError(e.getMessage());
        }
    }
}
