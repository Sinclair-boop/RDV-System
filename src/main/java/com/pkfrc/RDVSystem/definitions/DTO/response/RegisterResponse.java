package com.pkfrc.RDVSystem.definitions.DTO.response;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterResponse {
    private String ref;
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String roles;
}
