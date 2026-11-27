package com.maister.tisseursdedestin.features.demande.service;

import com.maister.tisseursdedestin.features.demande.data.entity.Demande;
import com.maister.tisseursdedestin.features.demande.data.enums.StatutDemande;
import com.maister.tisseursdedestin.features.demande.dto.request.DemandeRequest;
import com.maister.tisseursdedestin.features.demande.dto.response.DemandeResponse;
import com.maister.tisseursdedestin.features.demande.repository.DemandeRepository;
import com.maister.tisseursdedestin.features.notification.dto.request.NotificationRequest;
import com.maister.tisseursdedestin.features.notification.service.NotificationService;
import com.maister.tisseursdedestin.features.disponibilite.data.entity.Disponibilite;
import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import com.maister.tisseursdedestin.features.disponibilite.repository.DisponibiliteRepository;
import com.maister.tisseursdedestin.features.rencontre.data.entity.Rencontre;
import com.maister.tisseursdedestin.features.rencontre.data.enums.StatutRencontre;
import com.maister.tisseursdedestin.features.rencontre.repository.RencontreRepository;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DemandeServiceImpl implements DemandeService {

    private final DemandeRepository demandeRepository;
    private final NotificationService notificationService;
    private final RencontreRepository rencontreRepository;
    private final DisponibiliteRepository disponibiliteRepository;

    @Transactional
    @Override
    public DemandeResponse create(DemandeRequest request) {
        Demande demande = Demande.builder()
                .competenceLibelle(request.competenceLibelle() != null ? request.competenceLibelle().trim() : "")
                .classeOuGroupe(request.classeOuGroupe() != null ? request.classeOuGroupe().trim() : "")
                .nombreEleves(request.nombreEleves())
                .dateSouhaitee(request.dateSouhaitee())
                .message(request.message())
                .statut(request.statut() != null ? request.statut() : StatutDemande.EN_ATTENTE)
                .rencontreId(request.rencontreId())
                .intervenantNom(request.intervenantNom() != null ? request.intervenantNom().trim() : null)
                .build();
        Demande saved = demandeRepository.save(demande);
        notificationService.create(new NotificationRequest(
                "FONDATION",
                "Nouvelle demande de séance",
                saved.getClasseOuGroupe() + " demande « " + saved.getCompetenceLibelle() + " ».",
                "DEMANDE",
                "/app/demandes"
        ));
        notificationService.create(new NotificationRequest(
                "INTERVENANT",
                "Nouvelle sollicitation d'école",
                saved.getClasseOuGroupe() + " souhaite réserver « " + saved.getCompetenceLibelle() + " ».",
                "DEMANDE",
                "/app"
        ));
        return DemandeResponse.from(saved);
    }

    @Override
    public List<DemandeResponse> getAll() {
        return demandeRepository.findAll(Sort.by("id").descending()).stream().map(DemandeResponse::from).toList();
    }

    @Override
    public Page<DemandeResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return demandeRepository.findAll(pageable).map(DemandeResponse::from);
    }

    @Override
    public DemandeResponse getById(Long id) {
        Demande demande = demandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Demande non trouvée avec l'id : " + id));
        return DemandeResponse.from(demande);
    }

    @Transactional
    @Override
    public DemandeResponse update(Long id, DemandeRequest request) {
        Demande demande = demandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Demande non trouvée avec l'id : " + id));
        if (request.competenceLibelle() != null) demande.setCompetenceLibelle(request.competenceLibelle().trim());
        if (request.classeOuGroupe() != null) demande.setClasseOuGroupe(request.classeOuGroupe().trim());
        if (request.nombreEleves() != null) demande.setNombreEleves(request.nombreEleves());
        if (request.dateSouhaitee() != null) demande.setDateSouhaitee(request.dateSouhaitee());
        if (request.message() != null) demande.setMessage(request.message());
        if (request.rencontreId() != null) demande.setRencontreId(request.rencontreId());
        if (request.intervenantNom() != null) demande.setIntervenantNom(request.intervenantNom().trim());

        StatutDemande previous = demande.getStatut();
        if (request.statut() != null) demande.setStatut(request.statut());
        Demande saved = demandeRepository.save(demande);

        boolean decided = request.statut() != null && request.statut() != previous;
        boolean acceptedWithoutSeance = saved.getStatut() == StatutDemande.VALIDEE && saved.getRencontreId() == null;
        if (decided || acceptedWithoutSeance) {
            syncRencontre(saved);
        }
        return DemandeResponse.from(saved);
    }

    /**
     * Répercute la décision de la Fondation sur la rencontre liée : une demande acceptée
     * confirme la séance (elle apparaît alors « à venir » chez l'intervenant et l'école),
     * une demande refusée ou annulée la retire.
     */
    private void syncRencontre(Demande demande) {
        StatutRencontre target = switch (demande.getStatut()) {
            case VALIDEE -> StatutRencontre.VALIDEE;
            case REFUSEE -> StatutRencontre.REFUSEE;
            case ANNULEE -> StatutRencontre.ANNULEE;
            default -> null;
        };
        if (target == null) return;

        Rencontre rencontre = findLinkedRencontre(demande);
        if (rencontre == null && target == StatutRencontre.VALIDEE) {
            rencontre = createRencontreFromDemande(demande);
        }
        if (rencontre == null) return;

        if (demande.getRencontreId() == null) {
            demande.setRencontreId(rencontre.getId());
            demandeRepository.save(demande);
        }
        rencontre.setStatutValidation(target);
        rencontreRepository.save(rencontre);

        if (target == StatutRencontre.VALIDEE) {
            notificationService.create(new NotificationRequest(
                    "INTERVENANT",
                    "Séance confirmée par la Fondation",
                    "« " + rencontre.getTitre() + " » avec " + rencontre.getEcoleNom()
                            + " est confirmée. Votre Arbre à palabres est prêt dans vos séances à venir.",
                    "SEANCE",
                    "/app/seances"
            ));
            notificationService.create(new NotificationRequest(
                    "ECOLE",
                    "Séance confirmée",
                    "« " + rencontre.getTitre() + " » avec " + rencontre.getIntervenantNom() + " est confirmée.",
                    "SEANCE",
                    "/app/seances"
            ));
        }
    }

    /**
     * Demande acceptée sans rencontre (anciennes demandes) : on crée la séance pour qu'elle
     * apparaisse « à venir ». L'intervenant est celui de la demande, sinon le propriétaire
     * du créneau libre réservé ce jour-là, qui passe alors en « RESERVEE ».
     */
    private Rencontre createRencontreFromDemande(Demande demande) {
        if (demande.getDateSouhaitee() == null) return null;

        String classeOuGroupe = demande.getClasseOuGroupe() == null ? "" : demande.getClasseOuGroupe();
        int sep = classeOuGroupe.lastIndexOf('·');
        String groupe = (sep > 0 ? classeOuGroupe.substring(0, sep) : classeOuGroupe).trim();
        String ecoleNom = sep > 0 ? classeOuGroupe.substring(sep + 1).trim() : null;
        String message = demande.getMessage() == null ? "" : demande.getMessage().toLowerCase();

        Disponibilite slot = disponibiliteRepository.findAll().stream()
                .filter(d -> demande.getDateSouhaitee().equals(d.getDate()))
                .filter(d -> d.getStatut() == StatutDisponibilite.LIBRE || d.getStatut() == StatutDisponibilite.RESERVEE)
                .filter(d -> demande.getIntervenantNom() == null
                        || (d.getIntervenantNom() != null && d.getIntervenantNom().toLowerCase()
                        .contains(lastToken(demande.getIntervenantNom()))))
                .findFirst()
                .orElse(null);

        String intervenantNom = demande.getIntervenantNom() != null
                ? demande.getIntervenantNom()
                : (slot != null ? slot.getIntervenantNom() : null);
        if (intervenantNom == null) return null;

        java.time.LocalTime debut = slot != null ? slot.getHeureDebut() : java.time.LocalTime.of(10, 0);
        int duree = slot != null && slot.getDureeMinutes() != null ? slot.getDureeMinutes() : 90;
        java.time.LocalTime fin = debut.plusMinutes(duree);
        String format = message.contains("en ligne") ? "En ligne"
                : (slot != null && slot.getFormat() != null ? slot.getFormat() : "Présentiel");

        Rencontre rencontre = rencontreRepository.save(Rencontre.builder()
                .titre(demande.getCompetenceLibelle())
                .date(demande.getDateSouhaitee())
                .heureDebut(debut)
                .plageHoraire(String.format("%02dh%02d – %02dh%02d", debut.getHour(), debut.getMinute(), fin.getHour(), fin.getMinute()))
                .dureeMinutes(duree)
                .nombrePlaces(demande.getNombreEleves() != null ? demande.getNombreEleves() : 15)
                .intervenantNom(intervenantNom)
                .ecoleNom(ecoleNom)
                .secteur(slot != null ? slot.getSecteur() : null)
                .format(format)
                .groupe(groupe)
                .question1("Quelle question souhaitez-vous poser sur ce métier ?")
                .question2("Quelles études ou compétences vous semblent nécessaires ?")
                .statutValidation(StatutRencontre.EN_ATTENTE)
                .build());

        if (slot != null && slot.getStatut() == StatutDisponibilite.LIBRE) {
            slot.setStatut(StatutDisponibilite.RESERVEE);
            if (slot.getEcoleNom() == null) slot.setEcoleNom(ecoleNom);
            if (slot.getNombreEleves() == null) slot.setNombreEleves(demande.getNombreEleves());
            disponibiliteRepository.save(slot);
        }
        if (demande.getIntervenantNom() == null) {
            demande.setIntervenantNom(intervenantNom);
        }
        return rencontre;
    }

    private static String lastToken(String fullName) {
        String[] parts = fullName.trim().toLowerCase().split("\\s+");
        return parts[parts.length - 1];
    }

    /** Rencontre liée par id, ou à défaut (anciennes demandes) même date + même thème. */
    private Rencontre findLinkedRencontre(Demande demande) {
        if (demande.getRencontreId() != null) {
            return rencontreRepository.findById(demande.getRencontreId()).orElse(null);
        }
        if (demande.getDateSouhaitee() == null) return null;
        String theme = demande.getCompetenceLibelle() == null ? "" : demande.getCompetenceLibelle().trim();
        return rencontreRepository.findAll().stream()
                .filter(r -> demande.getDateSouhaitee().equals(r.getDate()))
                .filter(r -> r.getTitre() != null && r.getTitre().trim().equalsIgnoreCase(theme))
                .findFirst()
                .orElse(null);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!demandeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Demande non trouvée avec l'id : " + id);
        }
        demandeRepository.deleteById(id);
    }
}
