package com.maister.tisseursdedestin.features.competence.service;

import com.maister.tisseursdedestin.features.competence.data.entity.Competence;
import com.maister.tisseursdedestin.features.competence.dto.request.CompetenceRequest;
import com.maister.tisseursdedestin.features.competence.dto.response.CompetenceResponse;
import com.maister.tisseursdedestin.features.competence.repository.CompetenceRepository;
import com.maister.tisseursdedestin.shared.exception.ResourceAlreadyExistsException;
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
public class CompetenceServiceImpl implements CompetenceService {

    private final CompetenceRepository competenceRepository;

    @Transactional
    @Override
    public CompetenceResponse create(CompetenceRequest request) {
        String libelle = request.libelle().trim();
        if (competenceRepository.existsByLibelleIgnoreCase(libelle)) {
            throw new ResourceAlreadyExistsException("Cette compétence existe déjà : " + libelle);
        }
        Competence competence = Competence.builder()
                .libelle(libelle)
                .secteur(request.secteur())
                .description(request.description())
                .build();
        return CompetenceResponse.from(competenceRepository.save(competence));
    }

    @Override
    public List<CompetenceResponse> getAll() {
        return competenceRepository.findAll().stream().map(CompetenceResponse::from).toList();
    }

    @Override
    public Page<CompetenceResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return competenceRepository.findAll(pageable).map(CompetenceResponse::from);
    }

    @Override
    public CompetenceResponse getById(Long id) {
        Competence competence = competenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compétence non trouvée avec l'id : " + id));
        return CompetenceResponse.from(competence);
    }

    @Transactional
    @Override
    public CompetenceResponse update(Long id, CompetenceRequest request) {
        Competence competence = competenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Compétence non trouvée avec l'id : " + id));
        competence.setLibelle(request.libelle().trim());
        competence.setSecteur(request.secteur());
        competence.setDescription(request.description());
        return CompetenceResponse.from(competenceRepository.save(competence));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!competenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Compétence non trouvée avec l'id : " + id);
        }
        competenceRepository.deleteById(id);
    }
}
