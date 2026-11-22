package com.maister.tisseursdedestin.features.rencontre.service;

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
                .intervenantNom(request.intervenantNom())
                .organisation(request.organisation())
                .ecoleNom(request.ecoleNom() != null ? request.ecoleNom() : "Lycée Seydina Limamou Laye")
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
        if (request.titre() != null) rencontre.setTitre(request.titre().trim());
        if (request.date() != null) rencontre.setDate(request.date());
        if (request.dateLabel() != null) rencontre.setDateLabel(request.dateLabel());
        if (request.heureDebut() != null) rencontre.setHeureDebut(request.heureDebut());
        if (request.plageHoraire() != null) rencontre.setPlageHoraire(request.plageHoraire());
        if (request.dureeMinutes() != null) rencontre.setDureeMinutes(request.dureeMinutes());
        if (request.nombrePlaces() != null) rencontre.setNombrePlaces(request.nombrePlaces());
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
        return RencontreResponse.from(rencontreRepository.save(rencontre));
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
