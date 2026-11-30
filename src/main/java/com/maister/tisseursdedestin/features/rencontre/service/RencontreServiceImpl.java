package com.maister.tisseursdedestin.features.rencontre.service;

import com.maister.tisseursdedestin.features.demande.data.entity.Demande;
import com.maister.tisseursdedestin.features.demande.data.enums.StatutDemande;
import com.maister.tisseursdedestin.features.demande.repository.DemandeRepository;
import com.maister.tisseursdedestin.features.disponibilite.data.entity.Disponibilite;
import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import com.maister.tisseursdedestin.features.disponibilite.repository.DisponibiliteRepository;
import com.maister.tisseursdedestin.features.notification.dto.request.NotificationRequest;
import com.maister.tisseursdedestin.features.notification.service.NotificationService;
import com.maister.tisseursdedestin.features.rencontre.data.entity.Rencontre;
import com.maister.tisseursdedestin.features.rencontre.data.enums.StatutRencontre;
import com.maister.tisseursdedestin.features.rencontre.dto.request.RencontreRequest;
import com.maister.tisseursdedestin.features.rencontre.dto.response.RencontreResponse;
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
public class RencontreServiceImpl implements RencontreService {

    private final RencontreRepository rencontreRepository;
    private final NotificationService notificationService;
    private final DemandeRepository demandeRepository;
    private final DisponibiliteRepository disponibiliteRepository;

    @Transactional
    @Override
    public RencontreResponse create(RencontreRequest request) {
        Rencontre rencontre = Rencontre.builder()
                .titre(request.titre().trim())
                .date(request.date())
                .dateLabel(request.dateLabel())
                .heureDebut(request.heureDebut())
                .plageHoraire(request.plageHoraire())
                .dureeMinutes(request.dureeMinutes() != null ? request.dureeMinutes() : 90)
                .nombrePlaces(request.nombrePlaces() != null ? request.nombrePlaces() : 15)
                .nombreFilles(request.nombreFilles())
                .nombreGarcons(request.nombreGarcons())
                .intervenantNom(request.intervenantNom())
                .organisation(request.organisation())
                .ecoleNom(request.ecoleNom() != null && !request.ecoleNom().isBlank() ? request.ecoleNom().trim() : "Établissement partenaire")
                .secteur(request.secteur() != null ? request.secteur() : "Numérique")
                .format(request.format() != null ? request.format() : "Présentiel")
                .lieu(request.lieu())
                .lieuCourt(request.lieuCourt())
                .groupe(request.groupe())
                .convocationEnvoyee(request.convocationEnvoyee() != null && request.convocationEnvoyee())
                .rappelTexte(request.rappelTexte())
                .question1(request.question1())
                .question2(request.question2())
                .noteStatut(request.noteStatut())
                .noteEvaluation(request.noteEvaluation())
                .statutValidation(request.statutValidation() != null ? request.statutValidation() : StatutRencontre.EN_ATTENTE)
                .build();
        return RencontreResponse.from(rencontreRepository.save(rencontre));
    }

    @Override
    public List<RencontreResponse> getAll() {
        return rencontreRepository.findAll(Sort.by("date").ascending()).stream().map(RencontreResponse::from).toList();
    }

    @Override
    public Page<RencontreResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return rencontreRepository.findAll(pageable).map(RencontreResponse::from);
    }

    @Override
    public RencontreResponse getById(Long id) {
        Rencontre rencontre = rencontreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rencontre non trouvée avec l'id : " + id));
        return RencontreResponse.from(rencontre);
    }

    @Transactional
    @Override
    public RencontreResponse update(Long id, RencontreRequest request) {
        Rencontre rencontre = rencontreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rencontre non trouvée avec l'id : " + id));
        StatutRencontre previousStatus = rencontre.getStatutValidation();

        if (request.titre() != null) rencontre.setTitre(request.titre().trim());
        if (request.date() != null) rencontre.setDate(request.date());
        if (request.dateLabel() != null) rencontre.setDateLabel(request.dateLabel());
        if (request.heureDebut() != null) rencontre.setHeureDebut(request.heureDebut());
        if (request.plageHoraire() != null) rencontre.setPlageHoraire(request.plageHoraire());
        if (request.dureeMinutes() != null) rencontre.setDureeMinutes(request.dureeMinutes());
        if (request.nombrePlaces() != null) rencontre.setNombrePlaces(request.nombrePlaces());
        if (request.nombreFilles() != null) rencontre.setNombreFilles(request.nombreFilles());
        if (request.nombreGarcons() != null) rencontre.setNombreGarcons(request.nombreGarcons());
        if (request.intervenantNom() != null) rencontre.setIntervenantNom(request.intervenantNom());
        if (request.organisation() != null) rencontre.setOrganisation(request.organisation());
        if (request.ecoleNom() != null) rencontre.setEcoleNom(request.ecoleNom());
        if (request.secteur() != null) rencontre.setSecteur(request.secteur());
        if (request.format() != null) rencontre.setFormat(request.format());
        if (request.lieu() != null) rencontre.setLieu(request.lieu());
        if (request.lieuCourt() != null) rencontre.setLieuCourt(request.lieuCourt());
        if (request.groupe() != null) rencontre.setGroupe(request.groupe());
        if (request.convocationEnvoyee() != null) rencontre.setConvocationEnvoyee(request.convocationEnvoyee());
        if (request.rappelTexte() != null) rencontre.setRappelTexte(request.rappelTexte());
        if (request.question1() != null) rencontre.setQuestion1(request.question1());
        if (request.question2() != null) rencontre.setQuestion2(request.question2());
        if (request.noteStatut() != null) rencontre.setNoteStatut(request.noteStatut());
        if (request.noteEvaluation() != null) rencontre.setNoteEvaluation(request.noteEvaluation());
        if (request.statutValidation() != null) rencontre.setStatutValidation(request.statutValidation());

        Rencontre saved = rencontreRepository.save(rencontre);

        if (request.statutValidation() != null && request.statutValidation() != previousStatus) {
            onStatutRencontreChanged(saved);
        }

        return RencontreResponse.from(saved);
    }

    private void onStatutRencontreChanged(Rencontre saved) {
        StatutRencontre next = saved.getStatutValidation();
        if (next == null) return;

        // 1. Synchroniser la demande liée pour garder le tableau de bord cohérent
        StatutDemande targetDemande = switch (next) {
            case VALIDEE -> StatutDemande.VALIDEE;
            case REFUSEE -> StatutDemande.REFUSEE;
            case ANNULEE -> StatutDemande.ANNULEE;
            default -> null;
        };
        if (targetDemande != null && saved.getId() != null) {
            List<Demande> linkedDemandes = demandeRepository.findAll().stream()
                    .filter(d -> saved.getId().equals(d.getRencontreId()))
                    .toList();
            for (Demande d : linkedDemandes) {
                if (d.getStatut() != targetDemande) {
                    d.setStatut(targetDemande);
                    demandeRepository.save(d);
                }
            }
        }

        // 2. Si déclinée ou annulée, libérer le créneau pour un autre établissement
        if ((next == StatutRencontre.REFUSEE || next == StatutRencontre.ANNULEE) && saved.getDate() != null) {
            List<Disponibilite> matchingSlots = disponibiliteRepository.findAll().stream()
                    .filter(s -> saved.getDate().equals(s.getDate()))
                    .filter(s -> s.getStatut() == StatutDisponibilite.RESERVEE)
                    .filter(s -> saved.getIntervenantNom() != null && s.getIntervenantNom() != null
                            && s.getIntervenantNom().trim().equalsIgnoreCase(saved.getIntervenantNom().trim()))
                    .toList();
            for (Disponibilite slot : matchingSlots) {
                slot.setStatut(StatutDisponibilite.LIBRE);
                slot.setEcoleNom(null);
                disponibiliteRepository.save(slot);
            }
        }

        // 3. Notifier l'école (et la Fondation / l'intervenant) avec la date et l'horaire exacts
        String speaker = saved.getIntervenantNom() != null && !saved.getIntervenantNom().isBlank()
                ? saved.getIntervenantNom().trim()
                : "L'intervenant";
        String ecole = saved.getEcoleNom() != null && !saved.getEcoleNom().isBlank()
                ? saved.getEcoleNom().trim()
                : "L'établissement";
        String whenLabel = formatWhenLabel(saved);
        String classesInfo = saved.getGroupe() != null && !saved.getGroupe().isBlank()
                ? " pour " + saved.getGroupe().split("·")[0].trim()
                : "";

        if (next == StatutRencontre.VALIDEE) {
            notificationService.create(new NotificationRequest(
                    "ECOLE",
                    "Séance confirmée par " + speaker,
                    speaker + " a confirmé la séance « " + saved.getTitre() + " » prévue le " + whenLabel + classesInfo + ".",
                    "SEANCE",
                    "/app/seances?seanceId=" + saved.getId()
            ));
            notificationService.create(new NotificationRequest(
                    "FONDATION",
                    "Séance confirmée par " + speaker,
                    speaker + " a validé la rencontre « " + saved.getTitre() + " » avec " + ecole + " (" + whenLabel + ").",
                    "SEANCE",
                    "/app/seances"
            ));
        } else if (next == StatutRencontre.REFUSEE) {
            notificationService.create(new NotificationRequest(
                    "ECOLE",
                    "Demande déclinée par " + speaker,
                    speaker + " n'est pas disponible pour « " + saved.getTitre() + " » (" + whenLabel + "). Vous pouvez choisir un autre créneau.",
                    "SEANCE",
                    "/app/reserver"
            ));
        } else if (next == StatutRencontre.ANNULEE) {
            notificationService.create(new NotificationRequest(
                    "INTERVENANT",
                    "Séance annulée",
                    ecole + " a annulé la séance « " + saved.getTitre() + " » prévue le " + whenLabel + ".",
                    "SEANCE",
                    "/app/seances"
            ));
        }
    }

    private static String formatWhenLabel(Rencontre r) {
        String datePart = r.getDateLabel() != null && !r.getDateLabel().isBlank()
                ? r.getDateLabel().trim()
                : (r.getDate() != null ? r.getDate().toString() : "date à confirmer");
        String timePart = "";
        if (r.getPlageHoraire() != null && !r.getPlageHoraire().isBlank()) {
            timePart = " (" + r.getPlageHoraire().trim() + ")";
        } else if (r.getHeureDebut() != null) {
            timePart = String.format(" (%02dh%02d)", r.getHeureDebut().getHour(), r.getHeureDebut().getMinute());
        }
        return datePart + timePart;
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!rencontreRepository.existsById(id)) {
            throw new ResourceNotFoundException("Rencontre non trouvée avec l'id : " + id);
        }
        rencontreRepository.deleteById(id);
    }
}
