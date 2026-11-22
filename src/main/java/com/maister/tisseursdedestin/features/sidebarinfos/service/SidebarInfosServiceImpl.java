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
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
        List<Ecole> ecoles = ecoleRepository.findAll();
        Ecole ecole = ecoles.stream()
                .filter(e -> email != null && e.getEmailContact() != null
                        && e.getEmailContact().equalsIgnoreCase(email))
                .findFirst()
                .orElse(ecoles.isEmpty() ? null : ecoles.get(0));

        List<Eleve> eleves = eleveRepository.findAll();
        long okCount = eleves.stream().filter(Eleve::isConsentementOk).count();

        return EcoleSidebarResponse.builder()
                .ecoleNom(ecole != null ? ecole.getNom() : "Établissement scolaire")
                .ecoleVille(ecole != null ? ecole.getVille() : "")
                .totalEleves(eleves.size())
                .consentementsOk(okCount)
                .consentementsEnAttente(Math.max(0, eleves.size() - okCount))
                .seancesCount(rencontreRepository.count())
                .build();
    }

    @Override
    public IntervenantSidebarResponse getIntervenantSidebar(String email) {
        List<Intervenant> intervenants = intervenantRepository.findAll();
        Intervenant current = intervenants.stream()
                .filter(i -> email != null && i.getEmail() != null
                        && i.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(intervenants.isEmpty() ? null : intervenants.get(0));

        long creneauxLibres = disponibiliteRepository.findAll().stream()
                .filter(d -> !d.isEstPassee() && d.getStatut() == StatutDisponibilite.LIBRE)
                .count();
        long demandesEnAttente = demandeRepository.findAll().stream()
                .filter(d -> d.getStatut() == StatutDemande.EN_ATTENTE)
                .count();

        return IntervenantSidebarResponse.builder()
                .intervenantNom(current != null ? current.getPrenom() + " " + current.getNom() : "Intervenant")
                .entreprise(current != null ? current.getEntreprise() : "")
                .secteur(current != null ? current.getSecteur() : "")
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
}
