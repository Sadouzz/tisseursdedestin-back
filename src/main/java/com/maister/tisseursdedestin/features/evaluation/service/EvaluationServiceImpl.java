package com.maister.tisseursdedestin.features.evaluation.service;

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

    @Transactional
    @Override
    public EvaluationResponse create(EvaluationRequest request) {
        Evaluation evaluation = Evaluation.builder()
                .note(request.note())
                .clarte(request.clarte())
                .competencesTransmises(request.competencesTransmises())
                .contenu(request.contenu())
                .dateEvaluation(request.dateEvaluation() != null ? request.dateEvaluation() : LocalDateTime.now())
                .build();
        return EvaluationResponse.from(evaluationRepository.save(evaluation));
    }

    @Override
    public List<EvaluationResponse> getAll() {
        return evaluationRepository.findAll().stream().map(EvaluationResponse::from).toList();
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
        evaluation.setNote(request.note());
        evaluation.setClarte(request.clarte());
        evaluation.setCompetencesTransmises(request.competencesTransmises());
        evaluation.setContenu(request.contenu());
        if (request.dateEvaluation() != null) {
            evaluation.setDateEvaluation(request.dateEvaluation());
        }
        return EvaluationResponse.from(evaluationRepository.save(evaluation));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!evaluationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Évaluation non trouvée avec l'id : " + id);
        }
        evaluationRepository.deleteById(id);
    }
}
