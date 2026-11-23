package com.maister.tisseursdedestin.features.ecole.service;

import com.maister.tisseursdedestin.features.ecole.data.entity.Ecole;
import com.maister.tisseursdedestin.features.ecole.data.enums.StatutValidationEcole;
import com.maister.tisseursdedestin.features.ecole.dto.request.EcoleRequest;
import com.maister.tisseursdedestin.features.ecole.dto.response.EcoleResponse;
import com.maister.tisseursdedestin.features.ecole.repository.EcoleRepository;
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
public class EcoleServiceImpl implements EcoleService {

    private final EcoleRepository ecoleRepository;

    @Transactional
    @Override
    public EcoleResponse create(EcoleRequest request) {
        Ecole ecole = Ecole.builder()
                .nom(request.nom().trim())
                .typeEtablissement(request.typeEtablissement())
                .ville(request.ville())
                .adresse(request.adresse())
                .niveaux(request.niveaux())
                .filieres(request.filieres())
                .nombreEleves(request.nombreEleves())
                .nomReferent(request.nomReferent())
                .fonctionReferent(request.fonctionReferent())
                .emailContact(request.emailContact())
                .telephone(request.telephone())
                .avatarUrl(request.avatarUrl() != null && !request.avatarUrl().isBlank() ? request.avatarUrl() : null)
                .origine(request.origine())
                .notifRappelJ2(request.notifRappelJ2() == null || request.notifRappelJ2())
                .notifReponseIntervenant(request.notifReponseIntervenant() == null || request.notifReponseIntervenant())
                .notifResumeHebdo(request.notifResumeHebdo() != null && request.notifResumeHebdo())
                .statutValidation(request.statutValidation() != null ? request.statutValidation() : StatutValidationEcole.EN_ATTENTE)
                .build();
        return EcoleResponse.from(ecoleRepository.save(ecole));
    }

    @Override
    public List<EcoleResponse> getAll() {
        return ecoleRepository.findAll().stream().map(EcoleResponse::from).toList();
    }

    @Override
    public Page<EcoleResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return ecoleRepository.findAll(pageable).map(EcoleResponse::from);
    }

    @Override
    public EcoleResponse getById(Long id) {
        Ecole ecole = ecoleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("École non trouvée avec l'id : " + id));
        return EcoleResponse.from(ecole);
    }

    @Transactional
    @Override
    public EcoleResponse update(Long id, EcoleRequest request) {
        Ecole ecole = ecoleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("École non trouvée avec l'id : " + id));
        if (request.nom() != null) ecole.setNom(request.nom().trim());
        if (request.typeEtablissement() != null) ecole.setTypeEtablissement(request.typeEtablissement());
        if (request.ville() != null) ecole.setVille(request.ville());
        if (request.adresse() != null) ecole.setAdresse(request.adresse());
        if (request.niveaux() != null) ecole.setNiveaux(request.niveaux());
        if (request.filieres() != null) ecole.setFilieres(request.filieres());
        if (request.nombreEleves() != null) ecole.setNombreEleves(request.nombreEleves());
        if (request.nomReferent() != null) ecole.setNomReferent(request.nomReferent());
        if (request.fonctionReferent() != null) ecole.setFonctionReferent(request.fonctionReferent());
        if (request.emailContact() != null) ecole.setEmailContact(request.emailContact());
        if (request.telephone() != null) ecole.setTelephone(request.telephone());
        if (request.avatarUrl() != null) {
            ecole.setAvatarUrl(request.avatarUrl().isBlank() ? null : request.avatarUrl());
        }
        if (request.origine() != null) ecole.setOrigine(request.origine());
        if (request.notifRappelJ2() != null) ecole.setNotifRappelJ2(request.notifRappelJ2());
        if (request.notifReponseIntervenant() != null) ecole.setNotifReponseIntervenant(request.notifReponseIntervenant());
        if (request.notifResumeHebdo() != null) ecole.setNotifResumeHebdo(request.notifResumeHebdo());
        if (request.statutValidation() != null) ecole.setStatutValidation(request.statutValidation());
        return EcoleResponse.from(ecoleRepository.save(ecole));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!ecoleRepository.existsById(id)) {
            throw new ResourceNotFoundException("École non trouvée avec l'id : " + id);
        }
        ecoleRepository.deleteById(id);
    }
}
