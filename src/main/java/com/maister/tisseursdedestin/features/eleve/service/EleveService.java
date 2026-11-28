package com.maister.tisseursdedestin.features.eleve.service;

import com.maister.tisseursdedestin.features.eleve.dto.request.EleveRequest;
import com.maister.tisseursdedestin.features.eleve.dto.response.EleveResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EleveService {
    EleveResponse create(EleveRequest request);
    List<EleveResponse> createBatch(List<EleveRequest> requests);
    List<EleveResponse> getAll();
    Page<EleveResponse> getAll(int page, int size);
    EleveResponse getById(Long id);
    EleveResponse update(Long id, EleveRequest request);
    void delete(Long id);
}
