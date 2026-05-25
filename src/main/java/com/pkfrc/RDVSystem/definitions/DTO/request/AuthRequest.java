package com.pkfrc.RDVSystem.definitions.DTO.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Credentials structure required to authenticate a user and generate a JWT access token")
public record AuthRequest(
        @Schema(description = "The registered email address or identifier used as the username", example = "admin@rdvsystem.com")
        @NotBlank(message = "Le nom d'utilisateur est obligatoire")
        String username,

        @Schema(description = "The secret password text matching the user registration entry", example = "SecureP@ss123!")
        @NotBlank(message = "Le mot de passe est obligatoire")
        String password
) {}