package com.pkfrc.RDVSystem.definitions.DTO.request;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Schema(description = "Payload required to update an existing appointment booking")
public record RdvUpdateRequest(
        @Schema(description = "Target appointment unique reference code", example = "RDV-A2B3C4D5")
        @NotBlank String refRdv,

        @Schema(description = "Updated date for the appointment", example = "2026-06-15")
        @NotNull LocalDate dateRdv,

        @Schema(description = "Updated start time string reference", example = "10:00:00")
        @NotBlank String refPlage,

        @Schema(description = "Updated service reference code", example = "SRV_RH")
        @NotBlank String refService,

        @Schema(description = "Updated detailed reason for booking", example = "Entretien de suivi annuel")
        @NotBlank String motifRdv,

        @Schema(description = "Updated status of the booking (PENDING, CONFIRMED, CANCELLED)", example = "CONFIRMED")
        @NotBlank String statut,

        @Schema(description = "Current version token value used for optimistic locking security check", example = "0")
        @NotNull Long version
) {}
