package com.maister.tisseursdedestin.features.accordparental.service;

import com.maister.tisseursdedestin.features.accordparental.data.entity.AccordParental;
import com.maister.tisseursdedestin.features.accordparental.data.enums.StatutAccordParental;
import com.maister.tisseursdedestin.features.accordparental.dto.request.AccordParentalRequest;
import com.maister.tisseursdedestin.features.accordparental.dto.response.AccordParentalResponse;
import com.maister.tisseursdedestin.features.accordparental.repository.AccordParentalRepository;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccordParentalServiceImpl implements AccordParentalService {

    private final AccordParentalRepository accordParentalRepository;

    @Transactional
    @Override
    public AccordParentalResponse create(AccordParentalRequest request) {
        AccordParental accord = AccordParental.builder()
                .nomParent(request.nomParent())
                .telephoneParent(request.telephoneParent())
                .statut(request.statut() != null ? request.statut() : StatutAccordParental.NON_RECUEILLI)
                .forme(request.forme())
                .documentUrl(request.documentUrl())
                .dateRecueil(request.dateRecueil())
                .build();
        return AccordParentalResponse.from(accordParentalRepository.save(accord));
    }

    @Override
    public List<AccordParentalResponse> getAll() {
        return accordParentalRepository.findAll().stream().map(AccordParentalResponse::from).toList();
    }

    @Override
    public Page<AccordParentalResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return accordParentalRepository.findAll(pageable).map(AccordParentalResponse::from);
    }

    @Override
    public AccordParentalResponse getById(Long id) {
        AccordParental accord = accordParentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Accord parental non trouvé avec l'id : " + id));
        return AccordParentalResponse.from(accord);
    }

    @Transactional
    @Override
    public AccordParentalResponse update(Long id, AccordParentalRequest request) {
        AccordParental accord = accordParentalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Accord parental non trouvé avec l'id : " + id));
        accord.setNomParent(request.nomParent());
        accord.setTelephoneParent(request.telephoneParent());
        if (request.statut() != null) {
            accord.setStatut(request.statut());
        }
        accord.setForme(request.forme());
        accord.setDocumentUrl(request.documentUrl());
        accord.setDateRecueil(request.dateRecueil());
        return AccordParentalResponse.from(accordParentalRepository.save(accord));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!accordParentalRepository.existsById(id)) {
            throw new ResourceNotFoundException("Accord parental non trouvé avec l'id : " + id);
        }
        accordParentalRepository.deleteById(id);
    }
}
