package com.maister.tisseursdedestin.features.disponibilite.service;

import com.maister.tisseursdedestin.features.disponibilite.data.entity.Disponibilite;
import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import com.maister.tisseursdedestin.features.disponibilite.dto.request.DisponibiliteRequest;
import com.maister.tisseursdedestin.features.disponibilite.dto.response.DisponibiliteResponse;
import com.maister.tisseursdedestin.features.disponibilite.repository.DisponibiliteRepository;
import com.maister.tisseursdedestin.features.intervenant.data.entity.Intervenant;
import com.maister.tisseursdedestin.features.intervenant.repository.IntervenantRepository;
import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DisponibiliteServiceImpl implements DisponibiliteService {

    private final DisponibiliteRepository disponibiliteRepository;
    private final IntervenantRepository intervenantRepository;

    @Transactional
    @Override
    public DisponibiliteResponse create(DisponibiliteRequest request) {
        Optional<Intervenant> authFiche = findAuthenticatedIntervenantFiche();

        String resolvedName = resolveIntervenantNom(request.intervenantNom(), authFiche.orElse(null));
        String resolvedSecteur = request.secteur() != null && !request.secteur().isBlank()
                ? request.secteur().trim()
                : authFiche.map(Intervenant::getSecteur).orElse(null);
        Integer resolvedEffectif = request.effectifMax() != null
                ? request.effectifMax()
                : authFiche.map(Intervenant::getEffectifMax).orElse(null);
        String resolvedCompetences = request.competencesVisees() != null && !request.competencesVisees().isBlank()
                ? request.competencesVisees().trim()
                : authFiche.map(Intervenant::getCompetencesDeclarees).orElse(null);

        Disponibilite disponibilite = Disponibilite.builder()
                .date(request.date())
                .heureDebut(request.heureDebut())
                .heureFin(request.heureFin())
                .dureeMinutes(request.dureeMinutes() != null ? request.dureeMinutes() : 90)
                .format(request.format() != null ? request.format() : "Présentiel")
                .intervenantNom(resolvedName)
                .ecoleNom(request.ecoleNom())
                .nombreEleves(request.nombreEleves())
                .estPassee(request.estPassee() != null && request.estPassee())
                .noteEvaluation(request.noteEvaluation())
                .remarqueEvaluation(request.remarqueEvaluation())
                .destinataireRemarque(request.destinataireRemarque())
                .titreMasterclass(request.titreMasterclass())
                .secteur(resolvedSecteur)
                .competencesVisees(resolvedCompetences)
                .objectifMasterclass(request.objectifMasterclass())
                .etape1Accroche(request.etape1Accroche())
                .etape2Atelier(request.etape2Atelier())
                .etape3Echange(request.etape3Echange())
                .niveauCible(request.niveauCible())
                .effectifMax(resolvedEffectif)
                .prerequisLogistiques(request.prerequisLogistiques())
                .lienVisioOuLieu(request.lienVisioOuLieu())
                .estPreparee(request.estPreparee() != null && request.estPreparee())
                .statut(request.statut() != null ? request.statut() : StatutDisponibilite.LIBRE)
                .build();
        return DisponibiliteResponse.from(disponibiliteRepository.save(disponibilite));
    }

    private Optional<Intervenant> findAuthenticatedIntervenantFiche() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof User user) {
            String email = user.getEmail();
            if (email != null && !email.isBlank()) {
                Optional<Intervenant> byEmail = intervenantRepository.findAll().stream()
                        .filter(i -> i.getEmail() != null && i.getEmail().equalsIgnoreCase(email))
                        .findFirst();
                if (byEmail.isPresent()) {
                    return byEmail;
                }
            }
            String first = user.getFirstName() != null ? user.getFirstName().trim() : "";
            String last = user.getLastName() != null ? user.getLastName().trim() : "";
            if (!first.isEmpty() && !last.isEmpty()) {
                return intervenantRepository.findAll().stream()
                        .filter(i -> i.getPrenom() != null && i.getNom() != null
                                && i.getPrenom().trim().equalsIgnoreCase(first)
                                && i.getNom().trim().equalsIgnoreCase(last))
                        .findFirst();
            }
        }
        return Optional.empty();
    }

    /**
     * Le créneau porte toujours le vrai nom de la personne qui le publie : nom fourni valide,
     * sinon fiche Intervenant du compte authentifié, sinon prénom + nom du compte User.
     * Jamais le nom d'un autre intervenant par défaut.
     */
    private String resolveIntervenantNom(String provided, Intervenant authFiche) {
        if (provided != null && !provided.isBlank() && !provided.trim().equalsIgnoreCase("Intervenant")) {
            return provided.trim();
        }
        if (authFiche != null) {
            String ficheName = ((authFiche.getPrenom() != null ? authFiche.getPrenom() : "") + " "
                    + (authFiche.getNom() != null ? authFiche.getNom() : "")).trim();
            if (!ficheName.isBlank()) {
                return ficheName;
            }
        }
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof User user) {
            String fullName = user.getFullName();
            if (fullName != null && !fullName.isBlank()) {
                return fullName.trim();
            }
            if (user.getUsername() != null && !user.getUsername().isBlank()) {
                return user.getUsername().trim();
            }
        }
        return "Intervenant";
    }

    @Override
    public List<DisponibiliteResponse> getAll() {
        return disponibiliteRepository.findAll(Sort.by("date").ascending().and(Sort.by("heureDebut").ascending()))
                .stream()
                .map(DisponibiliteResponse::from)
                .toList();
    }

    @Override
    public Page<DisponibiliteResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return disponibiliteRepository.findAll(pageable).map(DisponibiliteResponse::from);
    }

    @Override
    public DisponibiliteResponse getById(Long id) {
        Disponibilite disponibilite = disponibiliteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Disponibilité non trouvée avec l'id : " + id));
        return DisponibiliteResponse.from(disponibilite);
    }

    @Transactional
    @Override
    public DisponibiliteResponse update(Long id, DisponibiliteRequest request) {
        Disponibilite disponibilite = disponibiliteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Disponibilité non trouvée avec l'id : " + id));
        if (request.date() != null) disponibilite.setDate(request.date());
        if (request.heureDebut() != null) disponibilite.setHeureDebut(request.heureDebut());
        if (request.heureFin() != null) disponibilite.setHeureFin(request.heureFin());
        if (request.dureeMinutes() != null) disponibilite.setDureeMinutes(request.dureeMinutes());
        if (request.format() != null) disponibilite.setFormat(request.format());
        if (request.intervenantNom() != null && !request.intervenantNom().isBlank()) {
            String candidate = request.intervenantNom().trim();
            boolean existingHasRealName = disponibilite.getIntervenantNom() != null
                    && !disponibilite.getIntervenantNom().isBlank()
                    && !disponibilite.getIntervenantNom().trim().equalsIgnoreCase("Intervenant");
            if (!candidate.equalsIgnoreCase("Intervenant") || !existingHasRealName) {
                disponibilite.setIntervenantNom(candidate);
            }
        }
        if (request.ecoleNom() != null) disponibilite.setEcoleNom(request.ecoleNom());
        if (request.nombreEleves() != null) disponibilite.setNombreEleves(request.nombreEleves());
        if (request.estPassee() != null) disponibilite.setEstPassee(request.estPassee());
        if (request.noteEvaluation() != null) disponibilite.setNoteEvaluation(request.noteEvaluation());
        if (request.remarqueEvaluation() != null) disponibilite.setRemarqueEvaluation(request.remarqueEvaluation());
        if (request.destinataireRemarque() != null) disponibilite.setDestinataireRemarque(request.destinataireRemarque());
        if (request.titreMasterclass() != null) disponibilite.setTitreMasterclass(request.titreMasterclass());
        if (request.secteur() != null) disponibilite.setSecteur(request.secteur());
        if (request.competencesVisees() != null) disponibilite.setCompetencesVisees(request.competencesVisees());
        if (request.objectifMasterclass() != null) disponibilite.setObjectifMasterclass(request.objectifMasterclass());
        if (request.etape1Accroche() != null) disponibilite.setEtape1Accroche(request.etape1Accroche());
        if (request.etape2Atelier() != null) disponibilite.setEtape2Atelier(request.etape2Atelier());
        if (request.etape3Echange() != null) disponibilite.setEtape3Echange(request.etape3Echange());
        if (request.niveauCible() != null) disponibilite.setNiveauCible(request.niveauCible());
        if (request.effectifMax() != null) disponibilite.setEffectifMax(request.effectifMax());
        if (request.prerequisLogistiques() != null) disponibilite.setPrerequisLogistiques(request.prerequisLogistiques());
        if (request.lienVisioOuLieu() != null) disponibilite.setLienVisioOuLieu(request.lienVisioOuLieu());
        if (request.estPreparee() != null) disponibilite.setEstPreparee(request.estPreparee());
        if (request.statut() != null) disponibilite.setStatut(request.statut());
        return DisponibiliteResponse.from(disponibiliteRepository.save(disponibilite));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!disponibiliteRepository.existsById(id)) {
            throw new ResourceNotFoundException("Disponibilité non trouvée avec l'id : " + id);
        }
        disponibiliteRepository.deleteById(id);
    }
}
