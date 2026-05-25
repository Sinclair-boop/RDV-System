package com.pkfrc.RDVSystem;

import com.pkfrc.RDVSystem.definitions.DTO.request.RdvRequest;
import com.pkfrc.RDVSystem.exception.BusinessException;
import com.pkfrc.RDVSystem.models.PlageHoraire;
import com.pkfrc.RDVSystem.models.Services;
import com.pkfrc.RDVSystem.models.UserInfo;
import com.pkfrc.RDVSystem.models.repository.PlageHoraireRepository;
import com.pkfrc.RDVSystem.models.repository.RdvRepository;
import com.pkfrc.RDVSystem.models.repository.ServiceRepository;
import com.pkfrc.RDVSystem.models.repository.UserInfoRepository;
import com.pkfrc.RDVSystem.services.businessLogic.interfaces.RdvService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
@Transactional
public class RdvTransactionIntegrationTest {
    @Autowired private RdvService rdvService;
    @Autowired private RdvRepository rdvRepository;
    @Autowired private UserInfoRepository userRepository;
    @Autowired private ServiceRepository serviceRepository;
    @Autowired private PlageHoraireRepository plageRepository;

    private UserInfo manager;
    private UserInfo client;
    private Services targetService;
    private PlageHoraire slot;

    @BeforeEach
    void seedDatabase() {
        // Clean dynamic states
        rdvRepository.deleteAll();
        userRepository.deleteAll();
        serviceRepository.deleteAll();

        manager = userRepository.save(UserInfo.builder().ref("MGR-99").nom("Boss").prenom("Hugo").email("manager@company.com").password("secure").roles("ROLE_RESPONSABLE").build());
        client = userRepository.save(UserInfo.builder().ref("CLI-99").nom("User").prenom("John").email("john@client.com").password("secure").roles("ROLE_CLIENT").build());
        targetService = serviceRepository.save(Services.builder().ref("SRV-IT").nom("IT Support").build());
        // Seed unique slot mapping
        PlageHoraire newSlot = new PlageHoraire();
        newSlot.setHeureDebut(LocalTime.of(14, 0));
        newSlot.setHeureFin(LocalTime.of(15, 0));
        slot = plageRepository.save(newSlot);
    }

    @Test
    @DisplayName("Transaction should rollback completely and insert nothing if an invalid co-client email is added")
    void createRdv_TransactionalRollbackOnFailure() {
        long initialRdvCount = rdvRepository.count();
        LocalDate bookingDate = LocalDate.now().plusDays(5);

        // Payload supplies an invalid/unknown co-client email string address
        RdvRequest badRequest = new RdvRequest(
                "john@client.com",
                "SRV-IT",
                "manager@company.com",
                bookingDate,
                "14:00:00",
                "Broken Transaction Setup Test",
                List.of("ghost-user@doesnotexist.com")

        );

        // Execution must crash due to missing business dependencies mid-flight
        assertThatThrownBy(() -> rdvService.createRdv(badRequest))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Co-client introuvable");

        // Transaction check validation: Database state must remain unchanged (Rollback verified)
        long postFailureRdvCount = rdvRepository.count();
        assertThat(postFailureRdvCount).isEqualTo(initialRdvCount);
    }

    }

