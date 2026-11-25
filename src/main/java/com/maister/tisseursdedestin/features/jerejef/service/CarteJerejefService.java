package com.maister.tisseursdedestin.features.jerejef.service;

import com.maister.tisseursdedestin.features.jerejef.data.entity.CarteJerejef;
import com.maister.tisseursdedestin.features.jerejef.dto.request.CarteJerejefRequest;
import com.maister.tisseursdedestin.features.jerejef.dto.response.CarteJerejefResponse;
import com.maister.tisseursdedestin.features.jerejef.repository.CarteJerejefRepository;
import com.maister.tisseursdedestin.features.notification.dto.request.NotificationRequest;
import com.maister.tisseursdedestin.features.notification.service.NotificationService;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarteJerejefService {

    private final CarteJerejefRepository repository;
    private final NotificationService notificationService;

    @Transactional
    public CarteJerejefResponse create(CarteJerejefRequest req) {
        CarteJerejef entity = CarteJerejef.builder()
                .ecoleNom(req.ecoleNom().trim())
                .ville(req.ville() != null && !req.ville().isBlank() ? req.ville().trim() : "Dakar")
                .classeLabel(req.classeLabel().trim())
                .enseignantNom(req.enseignantNom() != null ? req.enseignantNom().trim() : null)
                .intervenantId(req.intervenantId())
                .intervenantNom(req.intervenantNom().trim())
                .intervenantEntreprise(req.intervenantEntreprise() != null ? req.intervenantEntreprise().trim() : null)
                .secteur(req.secteur() != null && !req.secteur().isBlank() ? req.secteur().trim() : "Orientation")
                .seanceTitre(req.seanceTitre() != null ? req.seanceTitre().trim() : null)
                .evaluationId(req.evaluationId())
                .rencontreId(req.rencontreId())
                .elevesTouches(req.elevesTouches() != null && req.elevesTouches() > 0 ? req.elevesTouches() : 20)
                .messageGratitude(req.messageGratitude().trim())
                .motDesEleves(req.motDesEleves() != null && !req.motDesEleves().isBlank() ? req.motDesEleves().trim() : null)
                .motifPalette(req.motifPalette() != null && !req.motifPalette().isBlank() ? req.motifPalette().trim() : "terracotta")
                .dateEnvoi(LocalDateTime.now())
                .build();

        CarteJerejef saved = repository.save(entity);

        // Notification chaleureuse en temps réel à l'intervenant (WebSocket + Toast Bobine)
        try {
            notificationService.create(new NotificationRequest(
                    "INTERVENANT",
                    "Carte Jërëjëf reçue de la " + saved.getClasseLabel() + " !",
                    saved.getMessageGratitude(),
                    "JEREJEF",
                    "/app/profil"
            ));
        } catch (Exception ignored) {
            // La carte reste sauvegardée même si la diffusion temps réel échoue
        }

        return CarteJerejefResponse.from(saved);
    }

    public List<CarteJerejefResponse> getAll() {
        return repository.findAllByOrderByDateEnvoiDesc().stream()
                .map(CarteJerejefResponse::from)
                .toList();
    }

    public List<CarteJerejefResponse> getByIntervenant(String nom) {
        if (nom == null || nom.isBlank()) {
            return getAll();
        }
        return repository.findByIntervenantNomContainingIgnoreCaseOrderByDateEnvoiDesc(nom.trim()).stream()
                .map(CarteJerejefResponse::from)
                .toList();
    }

    public CarteJerejefResponse getById(Long id) {
        return repository.findById(id)
                .map(CarteJerejefResponse::from)
                .orElseThrow(() -> new ResourceNotFoundException("Carte Jërëjëf introuvable : " + id));
    }
}
