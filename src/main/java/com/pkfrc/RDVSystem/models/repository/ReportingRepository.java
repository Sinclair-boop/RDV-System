package com.pkfrc.RDVSystem.models.repository;

import com.pkfrc.RDVSystem.models.Reporting;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ReportingRepository extends JpaRepository<Reporting, UUID> {
}
