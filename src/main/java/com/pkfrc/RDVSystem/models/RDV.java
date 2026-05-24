package com.pkfrc.RDVSystem.models;

import jakarta.persistence.Entity;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class RDV {
    private String motifRdv;
    private LocalDateTime rdvTime;
}
