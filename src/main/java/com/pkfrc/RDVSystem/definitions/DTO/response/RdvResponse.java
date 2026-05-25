package com.pkfrc.RDVSystem.definitions.DTO.response;

import java.time.LocalDate;
import java.util.List;

public record RdvResponse(
        String refRdv,
        String serviceNom,
        String responsableNom,
        LocalDate dateRdv,
        String plage,
        String statut,
        String motifRdv,
        List<String> clients
) {}
