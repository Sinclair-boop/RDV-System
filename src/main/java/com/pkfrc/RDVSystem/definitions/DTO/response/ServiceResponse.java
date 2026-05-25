package com.pkfrc.RDVSystem.definitions.DTO.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Service details returned by the API")
public record ServiceResponse(
        @Schema(description = "Database technical unique identifier (UUID)")
        UUID id,

        @Schema(description = "Unique alphanumeric reference code", example = "SRV_RH")
        String ref,

        @Schema(description = "Formal name of the service", example = "Ressources Humaines")
        String nom
) {}