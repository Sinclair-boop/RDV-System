package com.pkfrc.RDVSystem.controller.interfaces;

import com.pkfrc.RDVSystem.definitions.DTO.request.ServiceRequest;
import com.pkfrc.RDVSystem.definitions.DTO.request.ServiceUpdateRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.ServiceResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/services")
@Tag(name = "Service Management", description = "CRUD operations to manage system organizational services (RH, DAF, Compta, etc.)")
public interface ServiceController {

    @PostMapping("/create")
    @PreAuthorize("hasAnyRole('ROLE_CLIENT')")
    @Operation(
            summary = "Create a new service",
            description = "Saves a new service in the database. Fails if the reference code or service name is already taken.",
            responses = {
                    @ApiResponse(responseCode = "201", description = "Service successfully created", content = @Content(schema = @Schema(implementation = ServiceResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Invalid payload constraints supplied", content = @Content),
                    @ApiResponse(responseCode = "409", description = "Conflict: Reference or name already exists", content = @Content)
            }
    )
    ResponseEntity<ServiceResponse> createService(@Valid @RequestBody ServiceRequest request);

    @GetMapping
    @Operation(
            summary = "Retrieve all services",
            description = "Fetches a full unpaginated list of all active organizational services registered within RDVSystem.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "List of services fetched successfully")
            }
    )
    ResponseEntity<List<ServiceResponse>> getAllServices();

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a service by its ID",
            description = "Retrieves complete specific data for a single service targeting its unique database UUID lookup key.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Service details successfully retrieved", content = @Content(schema = @Schema(implementation = ServiceResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Business Exception: Service not found with specified UUID", content = @Content)
            }
    )
    ResponseEntity<ServiceResponse>     getServiceById(@PathVariable UUID id);

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing service",
            description = "Updates the formal name of a specific service. Validates name uniqueness conflict across other records.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Service successfully updated", content = @Content(schema = @Schema(implementation = ServiceResponse.class))),
                    @ApiResponse(responseCode = "400", description = "Validation failed or service record not found", content = @Content),
                    @ApiResponse(responseCode = "409", description = "Conflict: Proposed name is already claimed by another service", content = @Content)
            }
    )
    ResponseEntity<ServiceResponse> updateService(
            @PathVariable UUID id,
            @Valid @RequestBody ServiceUpdateRequest request);

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a service by its ID",
            description = "Removes a service from the database structure permanently using its technical UUID value.",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Service successfully destroyed. No content returned."),
                    @ApiResponse(responseCode = "400", description = "Business Exception: Target service record not found", content = @Content)
            }
    )
    ResponseEntity<Void> deleteService(@PathVariable UUID id);
}
