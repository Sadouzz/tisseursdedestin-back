package com.maister.tisseursdedestin.features.evaluation.service;

import com.maister.tisseursdedestin.features.eleve.data.entity.Eleve;
import com.maister.tisseursdedestin.features.eleve.repository.EleveRepository;
import com.maister.tisseursdedestin.features.evaluation.data.entity.Evaluation;
import com.maister.tisseursdedestin.features.evaluation.dto.request.EvaluationRequest;
import com.maister.tisseursdedestin.features.evaluation.dto.response.EvaluationResponse;
import com.maister.tisseursdedestin.features.evaluation.repository.EvaluationRepository;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EvaluationServiceImpl implements EvaluationService {

    private final EvaluationRepository evaluationRepository;
    private final EleveRepository eleveRepository;

    @Transactional
    @Override
    public EvaluationResponse create(EvaluationRequest request) {
        String eleveNom = request.eleveNom();
        Eleve linkedEleve = null;
        if (request.eleveId() != null) {
            linkedEleve = eleveRepository.findById(request.eleveId()).orElse(null);
            if (linkedEleve != null && (eleveNom == null || eleveNom.isBlank())) {
                eleveNom = linkedEleve.getPrenom() + " " + linkedEleve.getNom();
            }
        }

        Evaluation evaluation = Evaluation.builder()
                .eleveId(request.eleveId())
                .eleveNom(eleveNom)
                .rencontreId(request.rencontreId())
                .disponibiliteId(request.disponibiliteId())
                .seanceTitre(request.seanceTitre())
                .ecoleNom(request.ecoleNom())
                .intervenantNom(request.intervenantNom())
                .auteurRole(request.auteurRole() != null ? request.auteurRole() : "ECOLE")
                .note(request.note())
                .clarte(request.clarte())
                .competencesTransmises(request.competencesTransmises())
                .competencesNonAtteintes(request.competencesNonAtteintes())
                .retourEleve(request.retourEleve())
                .pisteOrientation(request.pisteOrientation())
                .contenu(request.contenu())
                .dateEvaluation(request.dateEvaluation() != null ? request.dateEvaluation() : LocalDateTime.now())
                .build();

        Evaluation saved = evaluationRepository.save(evaluation);

        if (linkedEleve != null) {
            syncEleveBilan(linkedEleve, saved);
        }

        return EvaluationResponse.from(saved);
    }

    @Override
    public List<EvaluationResponse> getAll() {
        return evaluationRepository.findAll(Sort.by("dateEvaluation").descending())
                .stream()
                .map(EvaluationResponse::from)
                .toList();
    }

    @Override
    public List<EvaluationResponse> getByEleveId(Long eleveId) {
        return evaluationRepository.findByEleveIdOrderByDateEvaluationDesc(eleveId)
                .stream()
                .map(EvaluationResponse::from)
                .toList();
    }

    @Override
    public Page<EvaluationResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return evaluationRepository.findAll(pageable).map(EvaluationResponse::from);
    }

    @Override
    public EvaluationResponse getById(Long id) {
        Evaluation evaluation = evaluationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Évaluation non trouvée avec l'id : " + id));
        return EvaluationResponse.from(evaluation);
    }

    @Transactional
    @Override
    public EvaluationResponse update(Long id, EvaluationRequest request) {
        Evaluation evaluation = evaluationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Évaluation non trouvée avec l'id : " + id));
        if (request.eleveId() != null) evaluation.setEleveId(request.eleveId());
        if (request.eleveNom() != null) evaluation.setEleveNom(request.eleveNom());
        if (request.rencontreId() != null) evaluation.setRencontreId(request.rencontreId());
        if (request.disponibiliteId() != null) evaluation.setDisponibiliteId(request.disponibiliteId());
        if (request.seanceTitre() != null) evaluation.setSeanceTitre(request.seanceTitre());
        if (request.ecoleNom() != null) evaluation.setEcoleNom(request.ecoleNom());
        if (request.intervenantNom() != null) evaluation.setIntervenantNom(request.intervenantNom());
        if (request.auteurRole() != null) evaluation.setAuteurRole(request.auteurRole());
        evaluation.setNote(request.note());
        evaluation.setClarte(request.clarte());
        evaluation.setCompetencesTransmises(request.competencesTransmises());
        evaluation.setCompetencesNonAtteintes(request.competencesNonAtteintes());
        evaluation.setRetourEleve(request.retourEleve());
        evaluation.setPisteOrientation(request.pisteOrientation());
        evaluation.setContenu(request.contenu());
        if (request.dateEvaluation() != null) {
            evaluation.setDateEvaluation(request.dateEvaluation());
        }
        Evaluation saved = evaluationRepository.save(evaluation);
        if (saved.getEleveId() != null) {
            eleveRepository.findById(saved.getEleveId()).ifPresent(eleve -> syncEleveBilan(eleve, saved));
        }
        return EvaluationResponse.from(saved);
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!evaluationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Évaluation non trouvée avec l'id : " + id);
        }
        evaluationRepository.deleteById(id);
    }

    private void syncEleveBilan(Eleve eleve, Evaluation eval) {
        if (eval.getNote() != null) {
            eleve.setBilanNote(eval.getNote());
        }
        if (eval.getSeanceTitre() != null && !eval.getSeanceTitre().isBlank()) {
            eleve.setBilanSeance(eval.getSeanceTitre());
        }
        if (eval.getContenu() != null && !eval.getContenu().isBlank()) {
            eleve.setBilanMentor(eval.getContenu());
            String summary = eval.getContenu().length() > 80
                    ? eval.getContenu().substring(0, 77) + "…"
                    : eval.getContenu();
            eleve.setBilanCourt(summary);
        }
        if (eval.getRetourEleve() != null && !eval.getRetourEleve().isBlank()) {
            eleve.setBilanEleve(eval.getRetourEleve());
        }
        if (eval.getPisteOrientation() != null && !eval.getPisteOrientation().isBlank()) {
            eleve.setBilanPiste(eval.getPisteOrientation());
        }
        eleveRepository.save(eleve);
    }
}
