package com.pkfrc.RDVSystem.models.repository;

import com.pkfrc.RDVSystem.models.PlageHoraire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalTime;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PlageHoraireRepository extends JpaRepository<PlageHoraire, UUID> {
    Optional<PlageHoraire> findByHeureDebut(LocalTime heureDebut);

    default Optional<PlageHoraire> findByHeureDebutString(String heureDebutStr) {
        try {
            LocalTime time = LocalTime.parse(heureDebutStr);
            return findByHeureDebut(time);
        } catch (Exception e) {
            return Optional.empty();
        }
    }
}
