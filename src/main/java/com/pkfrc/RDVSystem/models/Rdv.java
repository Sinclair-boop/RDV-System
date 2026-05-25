package com.pkfrc.RDVSystem.models;

import jakarta.persistence.Entity;

import com.pkfrc.RDVSystem.definitions.enums.RdvStatut;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@Entity
@Table(name = "T_rdv")
public class Rdv extends AbstractEntity {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(unique = true, nullable = false) private String refRdv;
    private String motifRdv;
    private LocalDate dateRdv;

    @Enumerated(EnumType.STRING)
    private RdvStatut statut;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "service_id")
    private Services services;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "responsable_id")
    private UserInfo responsable;

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "plage_id")
    private PlageHoraire plage;

    @ManyToMany
    @JoinTable(
            name = "t_rdv_clients",
            joinColumns = @JoinColumn(name = "rdv_id"),
            inverseJoinColumns = @JoinColumn(name = "client_id")
    )
    private List<UserInfo> clients;

    @Version
    private Long version;

}

