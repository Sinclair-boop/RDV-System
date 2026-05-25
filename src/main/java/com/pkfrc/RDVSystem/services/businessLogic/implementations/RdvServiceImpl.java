package com.pkfrc.RDVSystem.services.businessLogic.implementations;


import com.pkfrc.RDVSystem.definitions.DTO.request.RdvRequest;
import com.pkfrc.RDVSystem.definitions.DTO.request.RdvUpdateRequest;
import com.pkfrc.RDVSystem.definitions.DTO.response.RdvResponse;
import com.pkfrc.RDVSystem.definitions.enums.RdvStatut;
import com.pkfrc.RDVSystem.exception.BusinessException;
import com.pkfrc.RDVSystem.models.*;
import com.pkfrc.RDVSystem.models.repository.*;
import com.pkfrc.RDVSystem.services.businessLogic.interfaces.RdvService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RdvServiceImpl implements RdvService {

    private final RdvRepository rdvRepository;
    private final UserInfoRepository userRepository;
    private final ServiceRepository serviceRepository;
    private final PlageHoraireRepository plageRepository;

    @Transactional
    @Override
    public RdvResponse createRdv(RdvRequest request) {
        if (request.dateRdv().isBefore(LocalDate.now().plusDays(2))) {
            throw new BusinessException("Un RDV doit être pris au moins deux jours avant sa date.");
        }

        UserInfo responsable = userRepository.findByEmail(request.refResponsable())
                .orElseThrow(() -> new BusinessException("Responsable introuvable"));

        Services service = serviceRepository.findByRef(request.refService())
                .orElseThrow(() -> new BusinessException("Service introuvable"));

        PlageHoraire plage = plageRepository.findByHeureDebutString(request.refPlage())
                .orElseThrow(() -> new BusinessException("Plage horaire invalide"));

        rdvRepository.findConflictingRdvWithLock(responsable.getId(), plage.getId(), request.dateRdv())
                .ifPresent(r -> {
                    throw new BusinessException("Le responsable a déjà un RDV sur cette plage.");
                });

        List<UserInfo> clients = new ArrayList<>();
        UserInfo principalClient = userRepository.findByEmail(request.refClient())
                .orElseThrow(() -> new BusinessException("Client principal introuvable"));
        clients.add(principalClient);

        if (request.coClientsEmails() != null && !request.coClientsEmails().isEmpty()) {
            for (String email : request.coClientsEmails()) {
                UserInfo coClient = userRepository.findByEmail(email)
                        .orElseThrow(() -> new BusinessException("Co-client introuvable: " + email));
                clients.add(coClient);
            }
        }

        if (clients.size() > 2) {
            throw new BusinessException("Pour un RDV on peut avoir maximum deux personnes physiques.");
        }

        Rdv saved = rdvRepository.save(Rdv.builder()
                .dateRdv(request.dateRdv())
                .motifRdv(request.motifRdv())
                .refRdv("RDV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .statut(RdvStatut.PENDING)
                .responsable(responsable)
                .plage(plage)
                .clients(clients)
                .services(service)
                .version(0L)
                .build());

        return mapToResponse(saved);
    }

    @Override
    public RdvResponse getRdvByRef(String refRdv) {
        Rdv rdv = rdvRepository.findByRefRdv(refRdv)
                .orElseThrow(() -> new BusinessException("Rendez-vous introuvable avec la référence : " + refRdv));
        return mapToResponse(rdv);
    }

    @Override
    public List<RdvResponse> getAllRdvs() {
        return rdvRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<RdvResponse> getRdvsByClient(String clientEmail) {
        return rdvRepository.findByClientsEmail(clientEmail).stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional
    @Override
    public RdvResponse updateRdv(RdvUpdateRequest request) {
        Rdv rdv = rdvRepository.findByRefRdv(request.refRdv())
                .orElseThrow(() -> new BusinessException("Rendez-vous introuvable"));

        if (!rdv.getVersion().equals(request.version())) {
            throw new BusinessException("Conflit de modification détecté. Les données ont été mises à jour par un autre utilisateur.");
        }

        if (!rdv.getDateRdv().equals(request.dateRdv()) || !rdv.getPlage().getHeureDebut().toString().equals(request.refPlage())) {
            if (request.dateRdv().isBefore(LocalDate.now().plusDays(2))) {
                throw new BusinessException("Un RDV doit être reprogrammé au moins deux jours avant sa date.");
            }

            PlageHoraire newPlage = plageRepository.findByHeureDebutString(request.refPlage())
                    .orElseThrow(() -> new BusinessException("Plage horaire invalide"));

            rdvRepository.findConflictingRdvWithLock(rdv.getResponsable().getId(), newPlage.getId(), request.dateRdv())
                    .ifPresent(conflict -> {
                        if (!conflict.getId().equals(rdv.getId())) {
                            throw new BusinessException("Le responsable a déjà un RDV sur cette nouvelle plage.");
                        }
                    });
            rdv.setPlage(newPlage);
            rdv.setDateRdv(request.dateRdv());
        }

        Services service = serviceRepository.findByRef(request.refService())
                .orElseThrow(() -> new BusinessException("Service introuvable"));

        rdv.setServices(service);
        rdv.setMotifRdv(request.motifRdv());
        rdv.setStatut(RdvStatut.valueOf(request.statut().toUpperCase()));

        Rdv updated = rdvRepository.save(rdv);
        return mapToResponse(updated);
    }

    @Transactional
    @Override
    public void cancelRdv(String refRdv, Long version) {
        Rdv rdv = rdvRepository.findByRefRdv(refRdv)
                .orElseThrow(() -> new BusinessException("Rendez-vous introuvable"));

        if (!rdv.getVersion().equals(version)) {
            throw new BusinessException("Conflit détecté. Impossible d'annuler une version obsolète.");
        }

        rdv.setStatut(RdvStatut.CANCELLED);
        rdvRepository.save(rdv);
    }

    private RdvResponse mapToResponse(Rdv rdv) {
        return new RdvResponse(
                rdv.getRefRdv(),
                rdv.getServices().getNom(),
                rdv.getResponsable().getNom() + " " + rdv.getResponsable().getPrenom(),
                rdv.getDateRdv(),
                rdv.getPlage().getHeureDebut() + " - " + rdv.getPlage().getHeureFin(),
                rdv.getStatut().name(),
                rdv.getMotifRdv(),
                rdv.getClients().stream().map(UserInfo::getRef).toList()
        );
    }
}
