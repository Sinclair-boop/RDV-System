package com.pkfrc.RDVSystem.controller.interfaces;

import com.pkfrc.RDVSystem.definitions.DTO.request.RdvRequest;
import com.pkfrc.RDVSystem.definitions.DTO.request.RdvUpdateRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.APIResponse.ApiResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RequestMapping("/RDV")
@Tag(name = "Manage RDV controller", description = "Endpoints for creating, reading, updating, and cancelling appointment bookings.")
public interface RdvManagementController {
        @PostMapping("/create")
        @Operation(summary = "Cree un RDV")
        @PreAuthorize("hasAnyRole('ROLE_CLIENT')")
        ResponseEntity<ApiResponseDto> createRdv(@Valid @RequestBody RdvRequest request);

        @GetMapping("/{refRdv}")
        @Operation(summary = "Recuperer un RDV par sa reference unique")
        @PreAuthorize("hasAnyRole('ROLE_CLIENT', 'ROLE_RESPONSABLE', 'ROLE_ADMIN')")
        ResponseEntity<ApiResponseDto> getRdvByRef(@PathVariable String refRdv);

        @GetMapping("/all")
        @Operation(summary = "Recuperer tous les RDV du systeme")
        @PreAuthorize("hasAnyRole('ROLE_ADMIN')")
        ResponseEntity<ApiResponseDto> getAllRdvs();

        @PutMapping("/update")
        @Operation(summary = "Modifier un RDV existant (Verrouillage Optimiste)")
        @PreAuthorize("hasAnyRole('ROLE_CLIENT', 'ROLE_RESPONSABLE', 'ROLE_ADMIN')")
        ResponseEntity<ApiResponseDto> updateRdv(@Valid @RequestBody RdvUpdateRequest request);

        @DeleteMapping("/cancel/{refRdv}")
        @Operation(summary = "Annuler un RDV par sa reference unique")
        @PreAuthorize("hasAnyRole('ROLE_CLIENT', 'ROLE_ADMIN')")
        ResponseEntity<ApiResponseDto> cancelRdv(
                @PathVariable String refRdv,
                @RequestParam @Parameter(description = "Current version token value for lock safety check") Long version
        );
    }

