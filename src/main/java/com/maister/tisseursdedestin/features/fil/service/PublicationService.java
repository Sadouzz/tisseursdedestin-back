package com.maister.tisseursdedestin.features.fil.service;

import com.maister.tisseursdedestin.features.ecole.data.entity.Ecole;
import com.maister.tisseursdedestin.features.ecole.repository.EcoleRepository;
import com.maister.tisseursdedestin.features.fil.data.entity.Publication;
import com.maister.tisseursdedestin.features.fil.dto.request.PublicationRequest;
import com.maister.tisseursdedestin.features.fil.dto.response.PublicationResponse;
import com.maister.tisseursdedestin.features.fil.repository.PublicationRepository;
import com.maister.tisseursdedestin.features.intervenant.data.entity.Intervenant;
import com.maister.tisseursdedestin.features.intervenant.repository.IntervenantRepository;
import com.maister.tisseursdedestin.features.notification.dto.request.NotificationRequest;
import com.maister.tisseursdedestin.features.notification.service.NotificationService;
import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.features.user.data.enums.Role;
import com.maister.tisseursdedestin.shared.exception.BadRequestException;
import com.maister.tisseursdedestin.shared.exception.ForbiddenException;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import com.maister.tisseursdedestin.shared.exception.UnauthorizedException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class PublicationService {

    /** Types réservés à la Fondation. */
    private static final Set<String> FONDATION_ONLY = Set.of("EVENEMENT", "SPOTLIGHT");
    private static final Set<String> TYPES = Set.of("REALISATION", "JEREJEF", "EVENEMENT", "SPOTLIGHT", "ARBRE");

    private final PublicationRepository repository;
    private final IntervenantRepository intervenantRepository;
    private final EcoleRepository ecoleRepository;
    private final NotificationService notificationService;

    public List<PublicationResponse> getFeed() {
        User viewer = currentUser();
        Long viewerId = viewer != null ? viewer.getId() : null;
        boolean fondation = viewer != null && viewer.getRole() == Role.FONDATION;
        return repository.findByDeletedFalseOrderByEpingleDescCreatedAtDesc().stream()
                .map(p -> PublicationResponse.from(p, viewerId, fondation))
                .toList();
    }

    @Transactional
    public PublicationResponse create(PublicationRequest req) {
        User user = requireUser();
        String type = req.type().trim().toUpperCase();
        if (!TYPES.contains(type)) {
            throw new BadRequestException("Type de publication inconnu : " + type);
        }
        if (user.getRole() == Role.ECOLE && !"ARBRE".equals(type)) {
            throw new ForbiddenException("Les établissements peuvent partager l'arbre à palabres d'une séance, lire et réagir.");
        }
        if ("ARBRE".equals(type) && isBlank(req.arbreMentor())) {
            throw new BadRequestException("L'arbre à palabres partagé doit indiquer son intervenant.");
        }
        if (FONDATION_ONLY.contains(type) && user.getRole() != Role.FONDATION) {
            throw new ForbiddenException("Seule la Fondation peut publier un événement ou mettre un intervenant en avant.");
        }
        if ("SPOTLIGHT".equals(type) && isBlank(req.intervenantNom())) {
            throw new BadRequestException("Choisissez l'intervenant à mettre en avant.");
        }
        if ("JEREJEF".equals(type) && req.carteJerejefId() == null) {
            throw new BadRequestException("Choisissez la carte Jërëjëf à partager.");
        }

        String fullName = user.getFullName();
        Publication p = Publication.builder()
                .type(type)
                .auteurId(user.getId())
                .auteurNom(fullName != null && !fullName.isBlank() ? fullName.trim() : user.getUsername())
                .auteurRole(user.getRole().name())
                .auteurOrganisation(resolveOrganisation(user))
                .auteurAvatarUrl(user.getAvatarUrl())
                .titre(trimOrNull(req.titre()))
                .contenu(req.contenu().trim())
                .lienUrl(trimOrNull(req.lienUrl()))
                .lienLabel(trimOrNull(req.lienLabel()))
                .evenementDate(trimOrNull(req.evenementDate()))
                .evenementLieu(trimOrNull(req.evenementLieu()))
                .intervenantId(req.intervenantId())
                .intervenantNom(trimOrNull(req.intervenantNom()))
                .carteJerejefId(req.carteJerejefId())
                .arbreMentor(trimOrNull(req.arbreMentor()))
                .arbreMentorOrg(trimOrNull(req.arbreMentorOrg()))
                .arbreTitre(trimOrNull(req.arbreTitre()))
                .arbreRendezVous(trimOrNull(req.arbreRendezVous()))
                .arbreSujets(trimOrNull(req.arbreSujets()))
                .arbreClasses(trimOrNull(req.arbreClasses()))
                .build();
        Publication saved = repository.save(p);

        notifyAudience(saved);
        return PublicationResponse.from(saved, user.getId(), user.getRole() == Role.FONDATION);
    }

    @Transactional
    public PublicationResponse toggleReaction(Long id) {
        User user = requireUser();
        Publication p = find(id);
        if (!p.getReactions().remove(user.getId())) {
            p.getReactions().add(user.getId());
        }
        return PublicationResponse.from(repository.save(p), user.getId(), user.getRole() == Role.FONDATION);
    }

    @Transactional
    public PublicationResponse toggleEpingle(Long id) {
        User user = requireUser();
        if (user.getRole() != Role.FONDATION) {
            throw new ForbiddenException("Seule la Fondation peut épingler une publication.");
        }
        Publication p = find(id);
        p.setEpingle(!p.isEpingle());
        return PublicationResponse.from(repository.save(p), user.getId(), true);
    }

    @Transactional
    public void delete(Long id) {
        User user = requireUser();
        Publication p = find(id);
        boolean mine = user.getId().equals(p.getAuteurId());
        if (!mine && user.getRole() != Role.FONDATION) {
            throw new ForbiddenException("Vous ne pouvez supprimer que vos propres publications.");
        }
        p.setDeleted(true);
        repository.save(p);
    }

    private void notifyAudience(Publication p) {
        try {
            if ("EVENEMENT".equals(p.getType())) {
                String titre = "Nouvel événement : " + (p.getTitre() != null ? p.getTitre() : "Fondation M");
                for (String role : List.of("ECOLE", "INTERVENANT", "MECENE")) {
                    notificationService.create(new NotificationRequest(role, titre, abbreviate(p.getContenu()), "FIL", "/app/fil"));
                }
            } else if ("SPOTLIGHT".equals(p.getType())) {
                notificationService.create(new NotificationRequest("INTERVENANT",
                        "La Fondation met en avant " + p.getIntervenantNom(),
                        abbreviate(p.getContenu()), "FIL", "/app/fil"));
            }
        } catch (Exception ignored) {
            // La publication reste enregistrée même si la notification échoue
        }
    }

    private String resolveOrganisation(User user) {
        String email = user.getEmail() != null ? user.getEmail().trim() : "";
        return switch (user.getRole()) {
            case FONDATION -> "Fondation M";
            case INTERVENANT -> intervenantRepository.findAll().stream()
                    .filter(i -> matches(i, user))
                    .map(Intervenant::getEntreprise)
                    .filter(e -> e != null && !e.isBlank())
                    .findFirst().orElse(null);
            case ECOLE -> ecoleRepository.findAll().stream()
                    .filter(e -> e.getEmailContact() != null && e.getEmailContact().equalsIgnoreCase(email))
                    .map(Ecole::getNom)
                    .findFirst().orElse(null);
            case MECENE -> null;
        };
    }

    private boolean matches(Intervenant i, User user) {
        if (i.getEmail() != null && user.getEmail() != null && i.getEmail().equalsIgnoreCase(user.getEmail())) {
            return true;
        }
        return i.getPrenom() != null && i.getNom() != null && user.getFirstName() != null && user.getLastName() != null
                && i.getPrenom().trim().equalsIgnoreCase(user.getFirstName().trim())
                && i.getNom().trim().equalsIgnoreCase(user.getLastName().trim());
    }

    private Publication find(Long id) {
        return repository.findById(id)
                .filter(p -> !p.isDeleted())
                .orElseThrow(() -> new ResourceNotFoundException("Publication introuvable : " + id));
    }

    private User currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.getPrincipal() instanceof User u ? u : null;
    }

    private User requireUser() {
        User u = currentUser();
        if (u == null) {
            throw new UnauthorizedException("Connectez-vous pour publier ou réagir.");
        }
        return u;
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private static String trimOrNull(String s) {
        return isBlank(s) ? null : s.trim();
    }

    private static String abbreviate(String s) {
        return s.length() > 140 ? s.substring(0, 137) + "…" : s;
    }
}
