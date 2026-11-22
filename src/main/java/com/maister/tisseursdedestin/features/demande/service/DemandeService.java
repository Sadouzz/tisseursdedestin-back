package com.maister.tisseursdedestin.features.demande.service;

import com.maister.tisseursdedestin.features.demande.dto.request.DemandeRequest;
import com.maister.tisseursdedestin.features.demande.dto.response.DemandeResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface DemandeService {
    DemandeResponse create(DemandeRequest request);
    List<DemandeResponse> getAll();
    Page<DemandeResponse> getAll(int page, int size);
    DemandeResponse getById(Long id);
    DemandeResponse update(Long id, DemandeRequest request);
    void delete(Long id);
}
