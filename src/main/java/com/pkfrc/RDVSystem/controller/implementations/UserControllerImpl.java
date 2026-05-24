package com.pkfrc.RDVSystem.controller.implementations;

import com.pkfrc.RDVSystem.MainResponse;
import com.pkfrc.RDVSystem.controller.interfaces.UserController;
import com.pkfrc.RDVSystem.definitions.DTO.request.AuthRequest;
import com.pkfrc.RDVSystem.definitions.DTO.request.RegisterRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.ApiResponseDto;
import com.pkfrc.RDVSystem.services.implementations.JwtService;
import com.pkfrc.RDVSystem.services.implementations.UserInfoServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {

    private final UserInfoServiceImpl service;

    private final JwtService jwtService;

    private final AuthenticationManager authenticationManager;

    @Override
    public ResponseEntity<ApiResponseDto> welcome() {
        try{
            var message = "Welcome this endpoint is not secure";
            return MainResponse.responseOk(message);
        } catch (Exception e) {
            return MainResponse.responseInternalServerError();
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto> addNewUser(@RequestBody RegisterRequest userInfo) {
        try{
            return MainResponse.responseCreated(service.addUser(userInfo));
        } catch (Exception e) {
            return MainResponse.responseInternalServerError();
        }
    }

    @Override
    public ResponseEntity<ApiResponseDto> authenticateAndGetToken(@RequestBody AuthRequest authRequest) {
        try{
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );
            if (authentication.isAuthenticated()) {
                String token = jwtService.generateToken(authRequest.getUsername());
                return MainResponse.responseOk(token);
            } else {
                return MainResponse.responseUnAuthorized("Invalid user request!");
            }

        } catch (Exception e) {
            return MainResponse.responseInternalServerError(e.getMessage());
        }

    }


}
