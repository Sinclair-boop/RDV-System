package com.pkfrc.RDVSystem.controller.interfaces;

import com.pkfrc.RDVSystem.definitions.DTO.request.AuthRequest;
import com.pkfrc.RDVSystem.definitions.DTO.request.RegisterRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.ApiResponseDto;
import com.pkfrc.RDVSystem.models.UserInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/auth")
@Tag(name = "Manage authentication controller")
public interface UserController {
    @GetMapping("/welcome")
    ResponseEntity<ApiResponseDto> welcome();

    @PostMapping("/addNewUser")
    @Operation(summary = "creation d'un utilisateur en fonction de son role")
    ResponseEntity<ApiResponseDto> addNewUser(@RequestBody RegisterRequest userInfo);

    @PostMapping("/generateToken")
    @Operation(summary = "connexion d'un utilisateur")
    ResponseEntity<ApiResponseDto> authenticateAndGetToken(@RequestBody AuthRequest authRequest);

}
