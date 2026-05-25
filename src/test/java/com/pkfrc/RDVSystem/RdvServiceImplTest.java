package com.pkfrc.RDVSystem;

import com.pkfrc.RDVSystem.definitions.DTO.request.RdvRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.RdvResponse;
import com.pkfrc.RDVSystem.definitions.enums.RdvStatut;
import com.pkfrc.RDVSystem.exception.BusinessException;
import com.pkfrc.RDVSystem.models.PlageHoraire;
import com.pkfrc.RDVSystem.models.Rdv;
import com.pkfrc.RDVSystem.models.Services;
import com.pkfrc.RDVSystem.models.UserInfo;
import com.pkfrc.RDVSystem.models.repository.PlageHoraireRepository;
import com.pkfrc.RDVSystem.models.repository.RdvRepository;
import com.pkfrc.RDVSystem.models.repository.ServiceRepository;
import com.pkfrc.RDVSystem.models.repository.UserInfoRepository;
import com.pkfrc.RDVSystem.services.businessLogic.implementations.RdvServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RdvServiceImplTest {

    @Mock
    private RdvRepository rdvRepository;
    @Mock private UserInfoRepository userRepository;
    @Mock private ServiceRepository serviceRepository;
    @Mock private PlageHoraireRepository plageRepository;

    @InjectMocks
    private RdvServiceImpl rdvService;

    private UserInfo responsable;
    private UserInfo clientPrincipal;
    private Services servicesEntity;
    private PlageHoraire plageHoraire;
    private LocalDate validDate;

    @BeforeEach
    void setUp() {
        responsable = UserInfo.builder().id(UUID.randomUUID()).nom("Dupont").prenom("Jean").email("resp@test.com").ref("RESP-01").build();
        clientPrincipal = UserInfo.builder().id(UUID.randomUUID()).nom("Martin").prenom("Alice").email("client@test.com").ref("CLI-01").build();
        servicesEntity = Services.builder().id(UUID.randomUUID()).ref("SRV-RH").nom("Ressources Humaines").build();

        plageHoraire = new PlageHoraire();
        plageHoraire.setId(UUID.randomUUID());
        plageHoraire.setHeureDebut(LocalTime.of(8, 0));
        plageHoraire.setHeureFin(LocalTime.of(9, 0));

        validDate = LocalDate.now().plusDays(3);
    }

    @Test
    @DisplayName("Should create appointment successfully when all business rules are respected")
    void createRdv_Success() {
        RdvRequest request = new RdvRequest("client@test.com", "SRV-RH", "resp@test.com", validDate, "08:00:00", "Annual Review", Collections.emptyList());

        when(userRepository.findByEmail("resp@test.com")).thenReturn(Optional.of(responsable));
        when(serviceRepository.findByRef("SRV-RH")).thenReturn(Optional.of(servicesEntity));
        when(plageRepository.findByHeureDebutString("08:00:00")).thenReturn(Optional.of(plageHoraire));
        when(rdvRepository.findConflictingRdvWithLock(responsable.getId(), plageHoraire.getId(), validDate)).thenReturn(Optional.empty());
        when(userRepository.findByEmail("client@test.com")).thenReturn(Optional.of(clientPrincipal));

        Rdv savedMock = Rdv.builder()
                .refRdv("RDV-SUCCESS")
                .services(servicesEntity)
                .responsable(responsable)
                .plage(plageHoraire)
                .dateRdv(validDate)
                .statut(RdvStatut.PENDING)
                .motifRdv("Annual Review")
                .clients(List.of(clientPrincipal))
                .build();

        when(rdvRepository.save(any(Rdv.class))).thenReturn(savedMock);

        RdvResponse response = rdvService.createRdv(request);

        assertThat(response).isNotNull();
        assertThat(response.refRdv()).isEqualTo("RDV-SUCCESS");
        assertThat(response.statut()).isEqualTo("PENDING");
        verify(rdvRepository, times(1)).save(any(Rdv.class));
    }

    @Test
    @DisplayName("Should reject appointment creation if booking date is within 2 days from today")
    void createRdv_Exception_DateTooClose() {
        LocalDate illegalDate = LocalDate.now().plusDays(1);
        RdvRequest request = new RdvRequest("client@test.com", "SRV-RH", "resp@test.com", illegalDate, "08:00:00", "Urgent Meeting", Collections.emptyList());

        assertThatThrownBy(() -> rdvService.createRdv(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Un RDV doit être pris au moins deux jours avant sa date.");

        verifyNoInteractions(userRepository, serviceRepository, plageRepository, rdvRepository);
    }
    @Test
    @DisplayName("Should reject appointment if total client attendance limit exceeds 2 people")
    void createRdv_Exception_MaxClientsExceeded() {
        List<String> coClients = List.of("co1@test.com", "co2@test.com"); // 1 Principal + 2 Co-clients = 3 participants (Illegal)
        RdvRequest request = new RdvRequest("client@test.com", "SRV-RH", "resp@test.com", validDate, "08:00:00", "Group Debate", coClients);

        when(userRepository.findByEmail("resp@test.com")).thenReturn(Optional.of(responsable));
        when(serviceRepository.findByRef("SRV-RH")).thenReturn(Optional.of(servicesEntity));
        when(plageRepository.findByHeureDebutString("08:00:00")).thenReturn(Optional.of(plageHoraire));
        when(rdvRepository.findConflictingRdvWithLock(responsable.getId(), plageHoraire.getId(), validDate)).thenReturn(Optional.empty());
        when(userRepository.findByEmail("client@test.com")).thenReturn(Optional.of(clientPrincipal));
        when(userRepository.findByEmail("co1@test.com")).thenReturn(Optional.of(new UserInfo()));
        when(userRepository.findByEmail("co2@test.com")).thenReturn(Optional.of(new UserInfo()));

        assertThatThrownBy(() -> rdvService.createRdv(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("Pour un RDV on peut avoir maximum deux personnes physiques.");

        verify(rdvRepository, never()).save(any(Rdv.class));
    }


}
