package com.pkfrc.RDVSystem.definitions.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.List;

@Schema(description = "Payload structure required to request and book a new appointment")
public record RdvRequest(
        @Schema(description = "Unique email address identifying the primary client making the booking", example = "client.alpha@email.com")
        @NotBlank String refClient,

        @Schema(description = "Unique alphanumeric reference code of the target structural service", example = "SRV-003")
        @NotBlank String refService,

        @Schema(description = "Unique email address identifying the assigned account manager or supervisor", example = "responsable.rh@email.com")
        @NotBlank String refResponsable,

        @Schema(description = "The scheduled date for the appointment. Must be booked at least 2 days in advance.", example = "2026-06-15")
        @NotNull LocalDate dateRdv,

        @Schema(description = "The target hourly time-slot matching one of the 8 fixed daily periods", example = "09:00:00")
        @NotBlank String refPlage,

        @Schema(description = "Detailed justification or context concerning the reason for booking the meeting", example = "Entretien de recrutement annuel")
        @NotBlank String motifRdv,

        @Schema(description = "Optional list of companion client email addresses. Maximum total physical attendance is limited to 2 people.", example = "[\"co-client.beta@email.com\"]")
        List<String> coClientsEmails
) {}
