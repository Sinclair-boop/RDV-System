package com.pkfrc.RDVSystem.controller.interfaces;

import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.ApiResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@SecurityRequirement(name = "bearerAuth")
@RequestMapping("/manage-user")
@Tag(name = "Manage user controller")
public interface UserManagementController {
    @GetMapping("/getUser-by-email/{email}")
    @Operation(summary = "Recuperation d' un utilisateur par son email")
    @PreAuthorize("hasAnyRole('ROLE_RESPONSABLE')")
    ResponseEntity<ApiResponseDto> getUserByEmail(@PathVariable String email);
}
