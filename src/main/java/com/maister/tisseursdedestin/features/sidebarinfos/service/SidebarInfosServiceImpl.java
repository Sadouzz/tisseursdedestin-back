package com.maister.tisseursdedestin.features.sidebarinfos.service;

import com.maister.tisseursdedestin.features.demande.data.enums.StatutDemande;
import com.maister.tisseursdedestin.features.demande.repository.DemandeRepository;
import com.maister.tisseursdedestin.features.disponibilite.data.enums.StatutDisponibilite;
import com.maister.tisseursdedestin.features.disponibilite.repository.DisponibiliteRepository;
import com.maister.tisseursdedestin.features.ecole.data.entity.Ecole;
import com.maister.tisseursdedestin.features.ecole.repository.EcoleRepository;
import com.maister.tisseursdedestin.features.eleve.data.entity.Eleve;
import com.maister.tisseursdedestin.features.eleve.repository.EleveRepository;
import com.maister.tisseursdedestin.features.intervenant.data.entity.Intervenant;
import com.maister.tisseursdedestin.features.intervenant.repository.IntervenantRepository;
import com.maister.tisseursdedestin.features.rencontre.repository.RencontreRepository;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.EcoleSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.FondationSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.IntervenantSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.MeceneSidebarResponse;
import com.maister.tisseursdedestin.features.user.data.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SidebarInfosServiceImpl implements SidebarInfosService {

    private final EcoleRepository ecoleRepository;
    private final IntervenantRepository intervenantRepository;
    private final EleveRepository eleveRepository;
    private final DisponibiliteRepository disponibiliteRepository;
    private final DemandeRepository demandeRepository;
    private final RencontreRepository rencontreRepository;

    @Override
    public FondationSidebarResponse getFondationSidebar() {
        return FondationSidebarResponse.builder()
                .ecolesCount(ecoleRepository.count())
                .intervenantsCount(intervenantRepository.count())
                .elevesCount(eleveRepository.count())
                .creneauxCount(disponibiliteRepository.count())
                .demandesCount(demandeRepository.count())
                .seancesCount(rencontreRepository.count())
                .build();
    }

    @Override
    public EcoleSidebarResponse getEcoleSidebar(String email) {
        User authUser = getAuthenticatedUser();
        String effectiveEmail = (email != null && !email.isBlank())
                ? email.trim()
                : (authUser != null ? authUser.getEmail() : null);

        List<Ecole> ecoles = ecoleRepository.findAll();
        Ecole ecole = ecoles.stream()
                .filter(e -> effectiveEmail != null && e.getEmailContact() != null
                        && e.getEmailContact().equalsIgnoreCase(effectiveEmail))
                .findFirst()
                .orElseGet(() -> {
                    if (authUser == null) return null;
                    String fullName = normalizeName(authUser.getFullName());
                    if (fullName.isEmpty()) return null;
                    return ecoles.stream()
                            .filter(e -> normalizeName(e.getNomReferent()).equals(fullName))
                            .findFirst()
                            .orElse(null);
                });

        List<Eleve> eleves = eleveRepository.findAll();
        long okCount = eleves.stream().filter(Eleve::isConsentementOk).count();

        String ecoleNom = ecole != null && ecole.getNom() != null && !ecole.getNom().isBlank()
                ? ecole.getNom()
                : (authUser != null && !authUser.getFullName().isBlank()
                        ? "Établissement · " + authUser.getFullName()
                        : "Établissement scolaire");

        long seancesCount = ecole != null && ecole.getNom() != null
                ? rencontreRepository.findAll().stream()
                        .filter(r -> sameSchool(r.getEcoleNom(), ecole.getNom()))
                        .count()
                : 0L;

        return EcoleSidebarResponse.builder()
                .ecoleNom(ecoleNom)
                .ecoleVille(ecole != null && ecole.getVille() != null ? ecole.getVille() : "")
                .totalEleves(eleves.size())
                .consentementsOk(okCount)
                .consentementsEnAttente(Math.max(0, eleves.size() - okCount))
                .seancesCount(seancesCount)
                .build();
    }

    @Override
    public IntervenantSidebarResponse getIntervenantSidebar(String email) {
        User authUser = getAuthenticatedUser();
        String effectiveEmail = (email != null && !email.isBlank())
                ? email.trim()
                : (authUser != null ? authUser.getEmail() : null);

        List<Intervenant> intervenants = intervenantRepository.findAll();
        Intervenant current = intervenants.stream()
                .filter(i -> effectiveEmail != null && i.getEmail() != null
                        && i.getEmail().equalsIgnoreCase(effectiveEmail))
                .findFirst()
                .orElseGet(() -> {
                    if (authUser == null) return null;
                    String f = normalizeName(authUser.getFirstName());
                    String l = normalizeName(authUser.getLastName());
                    if (f.isEmpty() || l.isEmpty()) return null;
                    return intervenants.stream()
                            .filter(i -> normalizeName(i.getPrenom()).equals(f) && normalizeName(i.getNom()).equals(l))
                            .findFirst()
                            .orElse(null);
                });

        String prenom = current != null ? current.getPrenom() : (authUser != null ? authUser.getFirstName() : "");
        String nom = current != null ? current.getNom() : (authUser != null ? authUser.getLastName() : "");
        String fullDisplayName = ((prenom != null ? prenom : "") + " " + (nom != null ? nom : "")).trim();

        long creneauxLibres = disponibiliteRepository.findAll().stream()
                .filter(d -> !d.isEstPassee() && d.getStatut() == StatutDisponibilite.LIBRE)
                .filter(d -> speakerMatches(d.getIntervenantNom(), prenom, nom))
                .count();
        long demandesEnAttente = demandeRepository.findAll().stream()
                .filter(d -> d.getStatut() == StatutDemande.EN_ATTENTE)
                .filter(d -> speakerMatches(
                        d.getIntervenantNom() != null ? d.getIntervenantNom() : d.getMessage(),
                        prenom,
                        nom))
                .count();

        return IntervenantSidebarResponse.builder()
                .intervenantNom(!fullDisplayName.isEmpty() ? fullDisplayName : "Intervenant")
                .entreprise(current != null && current.getEntreprise() != null ? current.getEntreprise() : "")
                .secteur(current != null && current.getSecteur() != null ? current.getSecteur() : "")
                .creneauxLibresCount(creneauxLibres)
                .demandesEnAttenteCount(demandesEnAttente)
                .build();
    }

    @Override
    public MeceneSidebarResponse getMeceneSidebar() {
        return MeceneSidebarResponse.builder()
                .seancesFinanceesCount(rencontreRepository.count())
                .jeunesAccompagnesCount(eleveRepository.count())
                .build();
    }

    private User getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof User user) {
            return user;
        }
        return null;
    }

    private static String normalizeName(String raw) {
        if (raw == null) return "";
        String decomposed = Normalizer.normalize(raw, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
        return decomposed.toLowerCase()
                .replaceFirst("^(m|mme|mlle|dr|me|pr)\\.?\\s+", "")
                .replaceAll("\\s+", " ")
                .trim();
    }

    private static boolean speakerMatches(String speaker, String prenom, String nom) {
        String s = normalizeName(speaker);
        String last = normalizeName(nom);
        if (s.isEmpty() || last.isEmpty()) return false;
        List<String> tokens = Arrays.asList(s.split(" "));
        if (!tokens.contains(last) && !s.contains(last)) return false;
        String first = normalizeName(prenom);
        if (first.isEmpty()) return true;
        List<String> others = tokens.stream().filter(t -> !t.equals(last) && !last.contains(t)).toList();
        return others.isEmpty() || others.stream().anyMatch(t -> t.equals(first) || first.startsWith(t));
    }

    private static boolean sameSchool(String a, String b) {
        if (a == null || b == null) return false;
        String ka = normalizeName(a.split(",")[0]);
        String kb = normalizeName(b.split(",")[0]);
        return !ka.isEmpty() && !kb.isEmpty() && (ka.equals(kb) || ka.contains(kb) || kb.contains(ka));
    }
}
