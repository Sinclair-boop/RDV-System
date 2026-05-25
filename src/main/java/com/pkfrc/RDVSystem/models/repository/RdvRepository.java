package com.pkfrc.RDVSystem.models.repository;

import com.pkfrc.RDVSystem.models.Rdv;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RdvRepository extends JpaRepository<Rdv, UUID> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM Rdv r WHERE r.responsable.id = :responsableId AND r.plage.id = :plageId AND r.dateRdv = :dateRdv")
    Optional<Rdv> findConflictingRdvWithLock(UUID responsableId, UUID plageId, LocalDate dateRdv);
    Optional<Rdv> findByRefRdv(String refRdv);
    @Query("SELECT r FROM Rdv r JOIN r.clients c WHERE c.email = :email")
    List<Rdv> findByClientsEmail(String email);
}
