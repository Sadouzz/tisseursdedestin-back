package com.maister.tisseursdedestin.features.rencontre.service;

import com.maister.tisseursdedestin.features.rencontre.dto.request.RencontreRequest;
import com.maister.tisseursdedestin.features.rencontre.dto.response.RencontreResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface RencontreService {
    RencontreResponse create(RencontreRequest request);
    List<RencontreResponse> getAll();
    Page<RencontreResponse> getAll(int page, int size);
    RencontreResponse getById(Long id);
    RencontreResponse update(Long id, RencontreRequest request);
    void delete(Long id);
}
