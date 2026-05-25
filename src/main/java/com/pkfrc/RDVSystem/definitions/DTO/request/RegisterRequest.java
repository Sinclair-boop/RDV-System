package com.pkfrc.RDVSystem.definitions.DTO.request;

import com.pkfrc.RDVSystem.definitions.enums.Roles;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Account registration details required to create a new user profile in the system")
public record RegisterRequest(
@Schema(description = "Unique business reference identifier code for the user", example = "USR-CLI-2026")
@NotBlank(message = "La référence est obligatoire")
String ref,
@Schema(description = "User official family or last name", example = "Kouam")
@NotBlank(message = "Le nom est obligatoire")
String nom,

@Schema(description = "User given or first name", example = "Frank")
@NotBlank(message = "Le prénom est obligatoire")
String prenom,

@Schema(description = "Valid contact mobile or telephone line number string", example = "+237677123456")
@NotBlank(message = "Le téléphone est obligatoire")
String telephone,

@Schema(description = "Primary distinct email address used for system access and communications", example = "frank.kouam@email.com")
@NotBlank(message = "L'email est obligatoire")
@Email(message = "L'email doit être valide")
String email,

@Schema(description = "Raw raw text string chosen for system access security protection", example = "MyStrongP@ss2026!")
@NotBlank(message = "Le mot de passe est obligatoire")
String password,

@Schema(description = "System authorization permission access classification role type tier", example = "ROLE_CLIENT", allowableValues = {"ROLE_CLIENT", "ROLE_RESPONSABLE", "ROLE_ADMIN"})
@NotNull(message = "Le rôle est obligatoire")
Roles roles
) {}
