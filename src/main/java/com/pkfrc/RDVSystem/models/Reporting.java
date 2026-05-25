package com.pkfrc.RDVSystem.models;

import com.pkfrc.RDVSystem.definitions.enums.ImportanceNiveau;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "T_reporting")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reporting extends AbstractEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "date_creation", nullable = false, updatable = false)
    private LocalDateTime dateCreation;

    @Column(name = "type_operation", nullable = false)
    private String typeOperation;

    @Column(nullable = false)
    private String statut;

    @Enumerated(EnumType.STRING)
    @Column(name = "niveau_importance", nullable = false)
    private ImportanceNiveau niveauImportance;

    @Column(nullable = false, length = 2000)
    private String description;
}
