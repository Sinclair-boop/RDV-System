package com.pkfrc.RDVSystem.definitions.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Payload required to create a new organizational service")
public record ServiceRequest(
        @Schema(description = "Unique alphanumeric reference code", example = "SRV_RH")
        @NotBlank(message = "La référence du service est obligatoire")
        @Size(max = 50, message = "La référence ne doit pas dépasser 50 caractères")
        String ref,

        @Schema(description = "Full formal name of the service", example = "Ressources Humaines")
        @NotBlank(message = "Le nom du service est obligatoire")
        @Size(max = 100, message = "Le nom ne doit pas dépasser 100 caractères")
        String nom
) {}
