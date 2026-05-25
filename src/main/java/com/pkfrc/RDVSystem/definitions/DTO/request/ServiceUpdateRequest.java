package com.pkfrc.RDVSystem.definitions.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Payload required to update an existing service name")
public record ServiceUpdateRequest(
        @Schema(description = "New formal name of the service", example = "Ressources Humaines & RSE")
        @NotBlank(message = "Le nom du service est obligatoire")
        @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
        String nom
) {}
