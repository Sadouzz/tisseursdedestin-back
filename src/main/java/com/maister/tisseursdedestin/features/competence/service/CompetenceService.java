package com.maister.tisseursdedestin.features.competence.service;

import com.maister.tisseursdedestin.features.competence.dto.request.CompetenceRequest;
import com.maister.tisseursdedestin.features.competence.dto.response.CompetenceResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CompetenceService {
    CompetenceResponse create(CompetenceRequest request);
    List<CompetenceResponse> getAll();
    Page<CompetenceResponse> getAll(int page, int size);
    CompetenceResponse getById(Long id);
    CompetenceResponse update(Long id, CompetenceRequest request);
    void delete(Long id);
}
