package com.maister.tisseursdedestin.features.evaluation.service;

import com.maister.tisseursdedestin.features.evaluation.dto.request.EvaluationRequest;
import com.maister.tisseursdedestin.features.evaluation.dto.response.EvaluationResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EvaluationService {
    EvaluationResponse create(EvaluationRequest request);
    List<EvaluationResponse> getAll();
    List<EvaluationResponse> getByEleveId(Long eleveId);
    Page<EvaluationResponse> getAll(int page, int size);
    EvaluationResponse getById(Long id);
    EvaluationResponse update(Long id, EvaluationRequest request);
    void delete(Long id);
}
