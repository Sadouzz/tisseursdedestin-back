package com.maister.tisseursdedestin.features.eleve.service;

import com.maister.tisseursdedestin.features.eleve.data.entity.Eleve;
import com.maister.tisseursdedestin.features.eleve.dto.request.EleveRequest;
import com.maister.tisseursdedestin.features.eleve.dto.response.EleveResponse;
import com.maister.tisseursdedestin.features.eleve.repository.EleveRepository;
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
public class EleveServiceImpl implements EleveService {

    private final EleveRepository eleveRepository;

    private Eleve toEntity(EleveRequest request) {
        return Eleve.builder()
                .prenom(request.prenom().trim())
                .nom(request.nom().trim())
                .classe(request.classe() != null && !request.classe().isBlank() ? request.classe().trim() : "Terminale")
                .filiere(request.filiere() != null && !request.filiere().isBlank() ? request.filiere().trim() : "Numérique")
                .telephone(request.telephone())
                .emailParent(request.emailParent())
                .emailEleve(request.emailEleve())
                .estMineur(request.estMineur() == null || request.estMineur())
                .consentementOk(request.consentementOk() != null && request.consentementOk())
                .statutSeance(request.statutSeance() != null ? request.statutSeance() : "none")
                .presenceLabel(request.presenceLabel() != null ? request.presenceLabel() : "Aucune séance encore")
                .prochaineSeanceDate(request.prochaineSeanceDate())
                .prochaineSeanceMetier(request.prochaineSeanceMetier())
                .prochaineSeanceFormat(request.prochaineSeanceFormat())
                .convocationEnvoyee(request.convocationEnvoyee() != null && request.convocationEnvoyee())
                .motifStatut(request.motifStatut())
                .bilanNote(request.bilanNote())
                .bilanSeance(request.bilanSeance())
                .bilanMentor(request.bilanMentor())
                .bilanEleve(request.bilanEleve())
                .bilanPiste(request.bilanPiste())
                .bilanCourt(request.bilanCourt())
                .build();
    }

    @Transactional
    @Override
    public EleveResponse create(EleveRequest request) {
        return EleveResponse.from(eleveRepository.save(toEntity(request)));
    }

    @Transactional
    @Override
    public List<EleveResponse> createBatch(List<EleveRequest> requests) {
        if (requests == null || requests.isEmpty()) {
            return List.of();
        }
        List<Eleve> entities = requests.stream()
                .filter(r -> r != null && r.prenom() != null && !r.prenom().isBlank() && r.nom() != null && !r.nom().isBlank())
                .map(this::toEntity)
                .toList();
        return eleveRepository.saveAll(entities).stream().map(EleveResponse::from).toList();
    }

    @Override
    public List<EleveResponse> getAll() {
        return eleveRepository.findAll(Sort.by("id").ascending()).stream().map(EleveResponse::from).toList();
    }

    @Override
    public Page<EleveResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return eleveRepository.findAll(pageable).map(EleveResponse::from);
    }

    @Override
    public EleveResponse getById(Long id) {
        Eleve eleve = eleveRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Élève non trouvé avec l'id : " + id));
        return EleveResponse.from(eleve);
    }

    @Transactional
    @Override
    public EleveResponse update(Long id, EleveRequest request) {
        Eleve eleve = eleveRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Élève non trouvé avec l'id : " + id));
        if (request.prenom() != null) eleve.setPrenom(request.prenom().trim());
        if (request.nom() != null) eleve.setNom(request.nom().trim());
        if (request.classe() != null) eleve.setClasse(request.classe());
        if (request.filiere() != null) eleve.setFiliere(request.filiere());
        if (request.telephone() != null) eleve.setTelephone(request.telephone());
        if (request.emailParent() != null) eleve.setEmailParent(request.emailParent());
        if (request.emailEleve() != null) eleve.setEmailEleve(request.emailEleve());
        if (request.estMineur() != null) eleve.setEstMineur(request.estMineur());
        if (request.consentementOk() != null) eleve.setConsentementOk(request.consentementOk());
        if (request.statutSeance() != null) eleve.setStatutSeance(request.statutSeance());
        if (request.presenceLabel() != null) eleve.setPresenceLabel(request.presenceLabel());
        if (request.prochaineSeanceDate() != null) eleve.setProchaineSeanceDate(request.prochaineSeanceDate());
        if (request.prochaineSeanceMetier() != null) eleve.setProchaineSeanceMetier(request.prochaineSeanceMetier());
        if (request.prochaineSeanceFormat() != null) eleve.setProchaineSeanceFormat(request.prochaineSeanceFormat());
        if (request.convocationEnvoyee() != null) eleve.setConvocationEnvoyee(request.convocationEnvoyee());
        if (request.motifStatut() != null) eleve.setMotifStatut(request.motifStatut());
        if (request.bilanNote() != null) eleve.setBilanNote(request.bilanNote());
        if (request.bilanSeance() != null) eleve.setBilanSeance(request.bilanSeance());
        if (request.bilanMentor() != null) eleve.setBilanMentor(request.bilanMentor());
        if (request.bilanEleve() != null) eleve.setBilanEleve(request.bilanEleve());
        if (request.bilanPiste() != null) eleve.setBilanPiste(request.bilanPiste());
        if (request.bilanCourt() != null) eleve.setBilanCourt(request.bilanCourt());
        return EleveResponse.from(eleveRepository.save(eleve));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!eleveRepository.existsById(id)) {
            throw new ResourceNotFoundException("Élève non trouvé avec l'id : " + id);
        }
        eleveRepository.deleteById(id);
    }
}
