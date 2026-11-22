package com.maister.tisseursdedestin.features.demande.service;

import com.maister.tisseursdedestin.features.demande.data.entity.Demande;
import com.maister.tisseursdedestin.features.demande.data.enums.StatutDemande;
import com.maister.tisseursdedestin.features.demande.dto.request.DemandeRequest;
import com.maister.tisseursdedestin.features.demande.dto.response.DemandeResponse;
import com.maister.tisseursdedestin.features.demande.repository.DemandeRepository;
import com.maister.tisseursdedestin.features.notification.dto.request.NotificationRequest;
import com.maister.tisseursdedestin.features.notification.service.NotificationService;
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
public class DemandeServiceImpl implements DemandeService {

    private final DemandeRepository demandeRepository;
    private final NotificationService notificationService;

    @Transactional
    @Override
    public DemandeResponse create(DemandeRequest request) {
        Demande demande = Demande.builder()
                .competenceLibelle(request.competenceLibelle() != null ? request.competenceLibelle().trim() : "")
                .classeOuGroupe(request.classeOuGroupe() != null ? request.classeOuGroupe().trim() : "")
                .nombreEleves(request.nombreEleves())
                .dateSouhaitee(request.dateSouhaitee())
                .message(request.message())
                .statut(request.statut() != null ? request.statut() : StatutDemande.EN_ATTENTE)
                .build();
        Demande saved = demandeRepository.save(demande);
        notificationService.create(new NotificationRequest(
                "FONDATION",
                "Nouvelle demande de séance",
                saved.getClasseOuGroupe() + " demande « " + saved.getCompetenceLibelle() + " ».",
                "DEMANDE",
                "/app/demandes"
        ));
        notificationService.create(new NotificationRequest(
                "INTERVENANT",
                "Nouvelle sollicitation d'école",
                saved.getClasseOuGroupe() + " souhaite réserver « " + saved.getCompetenceLibelle() + " ».",
                "DEMANDE",
                "/app"
        ));
        return DemandeResponse.from(saved);
    }

    @Override
    public List<DemandeResponse> getAll() {
        return demandeRepository.findAll(Sort.by("id").descending()).stream().map(DemandeResponse::from).toList();
    }

    @Override
    public Page<DemandeResponse> getAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return demandeRepository.findAll(pageable).map(DemandeResponse::from);
    }

    @Override
    public DemandeResponse getById(Long id) {
        Demande demande = demandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Demande non trouvée avec l'id : " + id));
        return DemandeResponse.from(demande);
    }

    @Transactional
    @Override
    public DemandeResponse update(Long id, DemandeRequest request) {
        Demande demande = demandeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Demande non trouvée avec l'id : " + id));
        if (request.competenceLibelle() != null) demande.setCompetenceLibelle(request.competenceLibelle().trim());
        if (request.classeOuGroupe() != null) demande.setClasseOuGroupe(request.classeOuGroupe().trim());
        if (request.nombreEleves() != null) demande.setNombreEleves(request.nombreEleves());
        if (request.dateSouhaitee() != null) demande.setDateSouhaitee(request.dateSouhaitee());
        if (request.message() != null) demande.setMessage(request.message());
        if (request.statut() != null) demande.setStatut(request.statut());
        return DemandeResponse.from(demandeRepository.save(demande));
    }

    @Transactional
    @Override
    public void delete(Long id) {
        if (!demandeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Demande non trouvée avec l'id : " + id);
        }
        demandeRepository.deleteById(id);
    }
}
