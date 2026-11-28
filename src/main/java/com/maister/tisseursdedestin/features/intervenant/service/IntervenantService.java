package com.maister.tisseursdedestin.features.intervenant.service;

import com.maister.tisseursdedestin.features.intervenant.dto.request.IntervenantBatchRequest;
import com.maister.tisseursdedestin.features.intervenant.dto.request.IntervenantRequest;
import com.maister.tisseursdedestin.features.intervenant.dto.response.IntervenantResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IntervenantService {
    IntervenantResponse create(IntervenantRequest request);
    List<IntervenantResponse> createBatchForEntreprise(IntervenantBatchRequest request);
    List<IntervenantResponse> getAll();
    Page<IntervenantResponse> getAll(int page, int size);
    IntervenantResponse getById(Long id);
    IntervenantResponse update(Long id, IntervenantRequest request);
    void delete(Long id);
}
