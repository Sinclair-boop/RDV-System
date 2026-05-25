package com.pkfrc.RDVSystem.models.repository;

import com.pkfrc.RDVSystem.models.Services;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ServiceRepository extends JpaRepository<Services, UUID> {
    Optional<Services> findByRef(String ref);

    Optional<Services> findByNom(String nom);
}
