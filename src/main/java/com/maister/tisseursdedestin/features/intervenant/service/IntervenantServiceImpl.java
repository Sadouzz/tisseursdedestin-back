package com.maister.tisseursdedestin.features.intervenant.service;

import com.maister.tisseursdedestin.features.intervenant.data.entity.Intervenant;
import com.maister.tisseursdedestin.features.intervenant.data.enums.StatutValidationIntervenant;
import com.maister.tisseursdedestin.features.intervenant.dto.request.IntervenantRequest;
import com.maister.tisseursdedestin.features.intervenant.dto.response.IntervenantResponse;
import com.maister.tisseursdedestin.features.intervenant.repository.IntervenantRepository;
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
public class IntervenantServiceImpl implements IntervenantService {

    private static final List<String> DEFAULT_AVATARS = List.of(
            "/images/editorial/atelier-telecom.jpg",
            "/images/editorial/atelier-finance.jpg",
            "/images/editorial/atelier-medecine.jpg",
            "/images/editorial/atelier-agronomie.jpg",
            "/images/editorial/atelier-droit.jpg",
            "/images/editorial/alumni-fatou.jpg",
            "/images/editorial/alumni-oumar.jpg",
            "/images/editorial/alumni-aminata.jpg"
    );

    private final IntervenantRepository intervenantRepository;

    private String resolveDefaultAvatar(String provided, String seed) {
        if (provided != null && !provided.isBlank()) {
            return provided.trim();
        }
        int idx = Math.abs((seed == null ? "mentor" : seed).toLowerCase().hashCode()) % DEFAULT_AVATARS.size();
        return DEFAULT_AVATARS.get(idx);
    }

    @Transactional
    @Override
    public IntervenantResponse create(IntervenantRequest request) {
        String prenom = request.prenom().trim();
        String nom = request.nom().trim();
        Intervenant intervenant = Intervenant.builder()
                .prenom(prenom)
                .nom(nom)
                .email(request.email())
                .metier(request.metier())
                .entreprise(request.entreprise())
                .secteur(request.secteur() != null ? request.secteur() : "Numérique")
                .ville(request.ville())
                .avatarUrl(resolveDefaultAvatar(request.avatarUrl(), prenom + " " + nom))
                .bio(request.bio())
                .pourquoiJeTransmets(request.pourquoiJeTransmets())
                .personneInspirante(request.personneInspirante())
                .competencesDeclarees(request.competencesDeclarees())
                .objectifSeance(request.objectifSeance())
                .etape1Accroche(request.etape1Accroche())
                .etape2Atelier(request.etape2Atelier())
                .etape3Echange(request.etape3Echange())
                .niveauCible(request.niveauCible() != null ? request.niveauCible() : "Première")
                .prerequisLogistiques(request.prerequisLogistiques())
                .effectifMax(request.effectifMax() != null ? request.effectifMax() : 30)
                .precisionsLycee(request.precisionsLycee())
                .fichePubliee(request.fichePubliee() == null || request.fichePubliee())
                .statutValidation(request.statutValidation() != null ? request.statutValidation() : StatutValidationIntervenant.EN_ATTENTE)
                .build();
        return IntervenantResponse.from(intervenantRepository.save(intervenant));
    }

    @Override
    public List<IntervenantResponse> getAll() {
        return intervenantRepository.findAll(Sort.by("id").ascending()).stream().map(IntervenantResponse::from).toList();
    }

    @Override
    public Page<IntervenantResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return intervenantRepository.findAll(pageable).map(IntervenantResponse::from);
    }

    @Override
    public IntervenantResponse getById(Long id) {
        Intervenant intervenant = intervenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Intervenant non trouvé avec l'id : " + id));
        return IntervenantResponse.from(intervenant);
    }

    @Transactional
    @Override
    public IntervenantResponse update(Long id, IntervenantRequest request) {
        Intervenant intervenant = intervenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Intervenant non trouvé avec l'id : " + id));
        if (request.prenom() != null) intervenant.setPrenom(request.prenom().trim());
        if (request.nom() != null) intervenant.setNom(request.nom().trim());
        if (request.email() != null) intervenant.setEmail(request.email());
        if (request.metier() != null) intervenant.setMetier(request.metier());
        if (request.entreprise() != null) intervenant.setEntreprise(request.entreprise());
        if (request.secteur() != null) intervenant.setSecteur(request.secteur());
        if (request.ville() != null) intervenant.setVille(request.ville());
        if (request.avatarUrl() != null) {
            intervenant.setAvatarUrl(request.avatarUrl().isBlank() ? null : request.avatarUrl());
        }
        if (request.bio() != null) intervenant.setBio(request.bio());
        if (request.pourquoiJeTransmets() != null) intervenant.setPourquoiJeTransmets(request.pourquoiJeTransmets());
        if (request.personneInspirante() != null) intervenant.setPersonneInspirante(request.personneInspirante());
        if (request.competencesDeclarees() != null) intervenant.setCompetencesDeclarees(request.competencesDeclarees());
        if (request.objectifSeance() != null) intervenant.setObjectifSeance(request.objectifSeance());
        if (request.etape1Accroche() != null) intervenant.setEtape1Accroche(request.etape1Accroche());
        if (request.etape2Atelier() != null) intervenant.setEtape2Atelier(request.etape2Atelier());
        if (request.etape3Echange() != null) intervenant.setEtape3Echange(request.etape3Echange());
        if (request.niveauCible() != null) intervenant.setNiveauCible(request.niveauCible());
        if (request.prerequisLogistiques() != null) intervenant.setPrerequisLogistiques(request.prerequisLogistiques());
        if (request.effectifMax() != null) intervenant.setEffectifMax(request.effectifMax());
        if (request.precisionsLycee() != null) intervenant.setPrecisionsLycee(request.precisionsLycee());
        if (request.fichePubliee() != null) intervenant.setFichePubliee(request.fichePubliee());
        if (request.statutValidation() != null) intervenant.setStatutValidation(request.statutValidation());
        return IntervenantResponse.from(intervenantRepository.save(intervenant));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!intervenantRepository.existsById(id)) {
            throw new ResourceNotFoundException("Intervenant non trouvé avec l'id : " + id);
        }
        intervenantRepository.deleteById(id);
    }
}
