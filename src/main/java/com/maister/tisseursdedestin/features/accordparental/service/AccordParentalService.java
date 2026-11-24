package com.maister.tisseursdedestin.features.accordparental.service;

import com.maister.tisseursdedestin.features.accordparental.dto.request.AccordParentalRequest;
import com.maister.tisseursdedestin.features.accordparental.dto.request.ParentSignatureRequest;
import com.maister.tisseursdedestin.features.accordparental.dto.response.AccordParentalResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface AccordParentalService {
    AccordParentalResponse create(AccordParentalRequest request);
    List<AccordParentalResponse> getAll();
    Page<AccordParentalResponse> getAll(int page, int size);
    AccordParentalResponse getById(Long id);
    AccordParentalResponse getByEleveId(Long eleveId);
    AccordParentalResponse upsertForEleve(Long eleveId, AccordParentalRequest request);
    AccordParentalResponse genererLienSignature(Long eleveId, String ecoleNom);
    AccordParentalResponse getBySignToken(String token);
    AccordParentalResponse signerParParent(String token, ParentSignatureRequest request);
    AccordParentalResponse update(Long id, AccordParentalRequest request);
    void delete(Long id);
}
