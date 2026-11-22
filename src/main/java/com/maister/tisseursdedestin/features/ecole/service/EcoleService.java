package com.maister.tisseursdedestin.features.ecole.service;

import com.maister.tisseursdedestin.features.ecole.dto.request.EcoleRequest;
import com.maister.tisseursdedestin.features.ecole.dto.response.EcoleResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EcoleService {
    EcoleResponse create(EcoleRequest request);
    List<EcoleResponse> getAll();
    Page<EcoleResponse> getAll(int page, int size);
    EcoleResponse getById(Long id);
    EcoleResponse update(Long id, EcoleRequest request);
    void delete(Long id);
}
