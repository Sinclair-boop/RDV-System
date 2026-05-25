package com.pkfrc.RDVSystem.definitions.DTO.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record ReportingResponse(
        UUID id,
        LocalDateTime dateCreation,
        String typeOperation,
        String statut,
        String niveauImportance,
        String description
) {}
