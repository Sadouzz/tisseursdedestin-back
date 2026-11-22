package com.maister.tisseursdedestin.features.disponibilite.service;

import com.maister.tisseursdedestin.features.disponibilite.data.entity.Disponibilite;
import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import com.maister.tisseursdedestin.features.disponibilite.dto.request.DisponibiliteRequest;
import com.maister.tisseursdedestin.features.disponibilite.dto.response.DisponibiliteResponse;
import com.maister.tisseursdedestin.features.disponibilite.repository.DisponibiliteRepository;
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
                .intervenantNom(request.intervenantNom() != null ? request.intervenantNom() : "M. Baila Ndiaye")
                .ecoleNom(request.ecoleNom())
                .nombreEleves(request.nombreEleves())
                .estPassee(request.estPassee() != null && request.estPassee())
                .noteEvaluation(request.noteEvaluation())
                .remarqueEvaluation(request.remarqueEvaluation())
                .destinataireRemarque(request.destinataireRemarque())
                .statut(request.statut() != null ? request.statut() : StatutDisponibilite.LIBRE)
                .build();
        return DisponibiliteResponse.from(disponibiliteRepository.save(disponibilite));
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
