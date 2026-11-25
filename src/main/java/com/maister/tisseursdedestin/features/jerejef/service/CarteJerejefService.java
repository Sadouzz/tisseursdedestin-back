package com.maister.tisseursdedestin.features.jerejef.service;

import com.maister.tisseursdedestin.features.jerejef.data.entity.CarteJerejef;
import com.maister.tisseursdedestin.features.jerejef.dto.request.CarteJerejefRequest;
import com.maister.tisseursdedestin.features.jerejef.dto.response.CarteJerejefResponse;
import com.maister.tisseursdedestin.features.jerejef.repository.CarteJerejefRepository;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class CarteJerejefService {

    private static final Set<String> PALETTES = Set.of("terracotta", "oasis", "palme", "sable");

    private final CarteJerejefRepository repository;

    @Transactional(readOnly = true)
    public List<CarteJerejefResponse> getAll() {
        return repository.findAllByOrderByDateEnvoiDesc().stream().map(CarteJerejefResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public List<CarteJerejefResponse> getByIntervenant(String intervenantNom) {
        return repository.findByIntervenantNomContainingIgnoreCaseOrderByDateEnvoiDesc(intervenantNom)
                .stream().map(CarteJerejefResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public CarteJerejefResponse getById(Long id) {
        return CarteJerejefResponse.from(find(id));
    }

    @Transactional
    public CarteJerejefResponse create(CarteJerejefRequest r) {
        CarteJerejef carte = CarteJerejef.builder()
                .ecoleNom(r.ecoleNom().trim())
                .ville(r.ville())
                .classeLabel(r.classeLabel().trim())
                .enseignantNom(r.enseignantNom())
                .intervenantNom(r.intervenantNom().trim())
                .intervenantEntreprise(r.intervenantEntreprise())
                .secteur(r.secteur())
                .seanceTitre(r.seanceTitre())
                .rencontreId(r.rencontreId())
                .evaluationId(r.evaluationId())
                .elevesTouches(r.elevesTouches() != null ? r.elevesTouches() : 0)
                .messageGratitude(r.messageGratitude().trim())
                .motDesEleves(r.motDesEleves())
                .motifPalette(normalizePalette(r.motifPalette()))
                .dateEnvoi(LocalDateTime.now())
                .build();
        return CarteJerejefResponse.from(repository.save(carte));
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(find(id));
    }

    private CarteJerejef find(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Carte Jërëjëf non trouvée avec l'id : " + id));
    }

    private static String normalizePalette(String palette) {
        return palette != null && PALETTES.contains(palette) ? palette : "terracotta";
    }
}
