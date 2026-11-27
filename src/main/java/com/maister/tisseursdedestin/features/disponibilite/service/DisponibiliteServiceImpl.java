package com.maister.tisseursdedestin.features.disponibilite.service;

import com.maister.tisseursdedestin.features.disponibilite.data.entity.Disponibilite;
import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import com.maister.tisseursdedestin.features.disponibilite.dto.request.DisponibiliteRequest;
import com.maister.tisseursdedestin.features.disponibilite.dto.response.DisponibiliteResponse;
import com.maister.tisseursdedestin.features.disponibilite.repository.DisponibiliteRepository;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.features.user.data.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DisponibiliteServiceImpl implements DisponibiliteService {

    private final DisponibiliteRepository disponibiliteRepository;

    @Transactional
    @Override
    public DisponibiliteResponse create(DisponibiliteRequest request) {
        Disponibilite disponibilite = Disponibilite.builder()
                .date(request.date())
                .heureDebut(request.heureDebut())
                .heureFin(request.heureFin())
                .dureeMinutes(request.dureeMinutes() != null ? request.dureeMinutes() : 90)
                .format(request.format() != null ? request.format() : "Présentiel")
                .intervenantNom(resolveIntervenantNom(request.intervenantNom()))
                .ecoleNom(request.ecoleNom())
                .nombreEleves(request.nombreEleves())
                .estPassee(request.estPassee() != null && request.estPassee())
                .noteEvaluation(request.noteEvaluation())
                .remarqueEvaluation(request.remarqueEvaluation())
                .destinataireRemarque(request.destinataireRemarque())
                .titreMasterclass(request.titreMasterclass())
                .secteur(request.secteur())
                .competencesVisees(request.competencesVisees())
                .objectifMasterclass(request.objectifMasterclass())
                .etape1Accroche(request.etape1Accroche())
                .etape2Atelier(request.etape2Atelier())
                .etape3Echange(request.etape3Echange())
                .niveauCible(request.niveauCible())
                .effectifMax(request.effectifMax())
                .prerequisLogistiques(request.prerequisLogistiques())
                .lienVisioOuLieu(request.lienVisioOuLieu())
                .estPreparee(request.estPreparee() != null && request.estPreparee())
                .statut(request.statut() != null ? request.statut() : StatutDisponibilite.LIBRE)
                .build();
        return DisponibiliteResponse.from(disponibiliteRepository.save(disponibilite));
    }

    /**
     * Le créneau porte le nom de la personne qui le publie : nom fourni, sinon l'intervenant
     * authentifié. Jamais de nom d'un autre intervenant par défaut.
     */
    private String resolveIntervenantNom(String provided) {
        if (provided != null && !provided.isBlank()) {
            return provided.trim();
        }
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof User user && user.getRole() == Role.INTERVENANT) {
            String fullName = user.getFullName();
            if (!fullName.isBlank()) return fullName;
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
        if (request.intervenantNom() != null) disponibilite.setIntervenantNom(request.intervenantNom());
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
