package com.maister.tisseursdedestin.features.disponibilite.service;

import com.maister.tisseursdedestin.features.disponibilite.dto.request.DisponibiliteRequest;
import com.maister.tisseursdedestin.features.disponibilite.dto.response.DisponibiliteResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface DisponibiliteService {
    DisponibiliteResponse create(DisponibiliteRequest request);
    List<DisponibiliteResponse> getAll();
    Page<DisponibiliteResponse> getAll(int page, int size);
    DisponibiliteResponse getById(Long id);
    DisponibiliteResponse update(Long id, DisponibiliteRequest request);
    void delete(Long id);
}
