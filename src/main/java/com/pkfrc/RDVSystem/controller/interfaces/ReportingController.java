package com.pkfrc.RDVSystem.controller.interfaces;

import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.ApiResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@RequestMapping("/reporting")
@Tag(name = "Reporting System", description = "Données d'audit des opérations d'écriture de l'application.")
public  interface ReportingController {
    @GetMapping
    @Operation(summary = "Obtenir l'historique complet des étapes de persistance")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    ResponseEntity<ApiResponseDto> getPersistenceLogs();
}
