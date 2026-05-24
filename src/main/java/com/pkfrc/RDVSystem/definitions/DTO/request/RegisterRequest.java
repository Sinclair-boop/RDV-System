package com.pkfrc.RDVSystem.definitions.DTO.request;

import com.pkfrc.RDVSystem.definitions.enums.Roles;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterRequest {
    private String ref;
    private String nom;
    private String prenom;
    private String telephone;
    private String email;
    private String password;
    private Roles roles;
}
