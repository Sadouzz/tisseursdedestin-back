package com.maister.tisseursdedestin.features.dashboard.service;

import com.maister.tisseursdedestin.features.dashboard.dto.response.EcoleDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.dto.response.FondationDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.dto.response.IntervenantDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.dto.response.MeceneDashboardResponse;
import com.maister.tisseursdedestin.features.demande.data.entity.Demande;
import com.maister.tisseursdedestin.features.demande.data.enums.StatutDemande;
import com.maister.tisseursdedestin.features.demande.dto.response.DemandeResponse;
import com.maister.tisseursdedestin.features.demande.repository.DemandeRepository;
import com.maister.tisseursdedestin.features.disponibilite.data.entity.Disponibilite;
import com.maister.tisseursdedestin.features.disponibilite.dto.response.DisponibiliteResponse;
import com.maister.tisseursdedestin.features.disponibilite.repository.DisponibiliteRepository;
import com.maister.tisseursdedestin.features.ecole.data.entity.Ecole;
import com.maister.tisseursdedestin.features.ecole.data.enums.StatutValidationEcole;
import com.maister.tisseursdedestin.features.ecole.dto.response.EcoleResponse;
import com.maister.tisseursdedestin.features.ecole.repository.EcoleRepository;
import com.maister.tisseursdedestin.features.eleve.data.entity.Eleve;
import com.maister.tisseursdedestin.features.eleve.dto.response.EleveResponse;
import com.maister.tisseursdedestin.features.eleve.repository.EleveRepository;
import com.maister.tisseursdedestin.features.intervenant.data.entity.Intervenant;
import com.maister.tisseursdedestin.features.intervenant.data.enums.StatutValidationIntervenant;
import com.maister.tisseursdedestin.features.intervenant.dto.response.IntervenantResponse;
import com.maister.tisseursdedestin.features.intervenant.repository.IntervenantRepository;
import com.maister.tisseursdedestin.features.rencontre.data.entity.Rencontre;
import com.maister.tisseursdedestin.features.rencontre.data.enums.StatutRencontre;
import com.maister.tisseursdedestin.features.rencontre.dto.response.RencontreResponse;
import com.maister.tisseursdedestin.features.rencontre.repository.RencontreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private static final String[] MONTH_NAMES = {
            "Janv.", "Févr.", "Mars", "Avr.", "Mai", "Juin",
            "Juil.", "Août", "Sept.", "Oct.", "Nov.", "Déc."
    };

    private final EcoleRepository ecoleRepository;
    private final IntervenantRepository intervenantRepository;
    private final RencontreRepository rencontreRepository;
    private final DemandeRepository demandeRepository;
    private final EleveRepository eleveRepository;
    private final DisponibiliteRepository disponibiliteRepository;

    @Override
    public FondationDashboardResponse getFondationDashboard() {
        List<Ecole> ecoles = ecoleRepository.findAll();
        List<Intervenant> intervenants = intervenantRepository.findAll();
        List<Rencontre> rencontres = rencontreRepository.findAll();
        List<Demande> demandes = demandeRepository.findAll();
        List<Eleve> eleves = eleveRepository.findAll();

        long ecolesValidees = ecoles.stream()
                .filter(e -> e.getStatutValidation() == StatutValidationEcole.VALIDE)
                .count();
        long intervenantsValides = intervenants.stream()
                .filter(i -> i.getStatutValidation() == StatutValidationIntervenant.VALIDE)
                .count();
        long rencontresValidees = rencontres.stream()
                .filter(r -> r.getStatutValidation() == StatutRencontre.VALIDEE
                        || r.getStatutValidation() == StatutRencontre.TERMINEE)
                .count();
        long elevesAvecAccord = eleves.stream()
                .filter(Eleve::isConsentementOk)
                .count();
        long demandesEnAttente = demandes.stream()
                .filter(d -> d.getStatut() == StatutDemande.EN_ATTENTE)
                .count();

        return FondationDashboardResponse.builder()
                .totalEcoles(ecoles.size())
                .ecolesValidees(ecolesValidees)
                .totalIntervenants(intervenants.size())
                .intervenantsValides(intervenantsValides)
                .totalRencontres(rencontres.size())
                .rencontresValidees(rencontresValidees)
                .totalEleves(eleves.size())
                .elevesAvecAccord(elevesAvecAccord)
                .totalDemandes(demandes.size())
                .demandesEnAttente(demandesEnAttente)
                .ecoles(ecoles.stream().map(EcoleResponse::from).toList())
                .intervenants(intervenants.stream().map(IntervenantResponse::from).toList())
                .rencontres(rencontres.stream().map(RencontreResponse::from).toList())
                .demandes(demandes.stream().map(DemandeResponse::from).toList())
                .build();
    }

    @Override
    public EcoleDashboardResponse getEcoleDashboard(String email) {
        List<Ecole> ecoles = ecoleRepository.findAll();
        Ecole currentEcole = ecoles.stream()
                .filter(e -> email != null && e.getEmailContact() != null
                        && e.getEmailContact().equalsIgnoreCase(email))
                .findFirst()
                .orElse(ecoles.isEmpty() ? null : ecoles.get(0));

        List<Eleve> eleves = eleveRepository.findAll();
        long elevesAvecAccord = eleves.stream()
                .filter(Eleve::isConsentementOk)
                .count();

        List<RencontreResponse> prochaines = rencontreRepository.findAll().stream()
                .filter(r -> r.getStatutValidation() != StatutRencontre.ANNULEE)
                .limit(3)
                .map(RencontreResponse::from)
                .toList();

        List<EleveResponse> derniersRetours = eleves.stream()
                .filter(e -> e.getBilanNote() != null && e.getBilanMentor() != null)
                .limit(4)
                .map(EleveResponse::from)
                .toList();

        return EcoleDashboardResponse.builder()
                .ecole(currentEcole != null ? EcoleResponse.from(currentEcole) : null)
                .totalEleves(eleves.size())
                .elevesAvecAccord(elevesAvecAccord)
                .elevesEnAttenteAccord(Math.max(0, eleves.size() - elevesAvecAccord))
                .prochainesRencontres(prochaines)
                .derniersRetours(derniersRetours)
                .build();
    }

    @Override
    public IntervenantDashboardResponse getIntervenantDashboard(String email) {
        List<Intervenant> intervenants = intervenantRepository.findAll();
        Intervenant current = intervenants.stream()
                .filter(i -> email != null && i.getEmail() != null
                        && i.getEmail().equalsIgnoreCase(email))
                .findFirst()
                // Jamais la fiche d'un autre intervenant : sans fiche, le tableau de bord reste vide.
                .orElse(null);

        List<Disponibilite> dispos = disponibiliteRepository.findAll();
        String lastName = current != null && current.getNom() != null ? current.getNom().trim().toLowerCase() : "";

        // Demande d'école adressée à CET intervenant (nom enregistré, ou cité dans le message pour les anciennes).
        DemandeResponse demandeActive = demandeRepository.findAll().stream()
                .filter(d -> !lastName.isEmpty())
                .filter(d -> {
                    String target = d.getIntervenantNom() != null ? d.getIntervenantNom() : d.getMessage();
                    return target != null && target.toLowerCase().contains(lastName);
                })
                .sorted((a, b) -> Long.compare(b.getId(), a.getId()))
                .findFirst()
                .map(DemandeResponse::from)
                .orElse(null);
        java.util.function.Predicate<Disponibilite> isMine = d -> !lastName.isEmpty()
                && d.getIntervenantNom() != null
                && d.getIntervenantNom().toLowerCase().contains(lastName);

        List<DisponibiliteResponse> prochains = dispos.stream()
                .filter(d -> !d.isEstPassee())
                .filter(isMine)
                .limit(3)
                .map(DisponibiliteResponse::from)
                .toList();

        DisponibiliteResponse aEvaluer = dispos.stream()
                .filter(d -> d.isEstPassee() && d.getNoteEvaluation() == null)
                .filter(isMine)
                .findFirst()
                .map(DisponibiliteResponse::from)
                .orElse(null);

        List<DisponibiliteResponse> evaluees = dispos.stream()
                .filter(d -> d.isEstPassee() && d.getNoteEvaluation() != null)
                .filter(isMine)
                .map(DisponibiliteResponse::from)
                .toList();

        Map<Integer, Integer> monthCounts = new HashMap<>();
        for (Disponibilite d : dispos) {
            if (d.getDate() != null) {
                int m = d.getDate().getMonthValue();
                monthCounts.merge(m, 1, Integer::sum);
            }
        }
        int[] targetMonths = {7, 8, 9, 10, 11, 12};
        List<IntervenantDashboardResponse.MonthlyCountItem> activiteMensuelle = new ArrayList<>();
        for (int m : targetMonths) {
            int val = monthCounts.getOrDefault(m, 0);
            activiteMensuelle.add(IntervenantDashboardResponse.MonthlyCountItem.builder()
                    .label(MONTH_NAMES[m - 1])
                    .value(val)
                    .heightPx(Math.max(4, Math.min(120, val * 24)))
                    .build());
        }

        Map<String, Integer> sectorCounts = new HashMap<>();
        for (Rencontre r : rencontreRepository.findAll()) {
            String sec = r.getSecteur() != null ? r.getSecteur() : "Autre";
            sectorCounts.merge(sec, 1, Integer::sum);
        }
        for (Intervenant i : intervenants) {
            String sec = i.getSecteur() != null ? i.getSecteur() : "Autre";
            sectorCounts.putIfAbsent(sec, 1);
        }
        int maxSec = sectorCounts.values().stream().mapToInt(Integer::intValue).max().orElse(1);
        String mySec = current != null ? current.getSecteur() : null;
        List<IntervenantDashboardResponse.SectorStatItem> repartitionSecteurs = sectorCounts.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                .map(entry -> IntervenantDashboardResponse.SectorStatItem.builder()
                        .name(entry.getKey())
                        .value(entry.getValue())
                        .pct((int) Math.round((entry.getValue() * 100.0) / Math.max(1, maxSec)))
                        .primary(entry.getKey().equals(mySec))
                        .build())
                .toList();

        return IntervenantDashboardResponse.builder()
                .intervenant(current != null ? IntervenantResponse.from(current) : null)
                .demandeActive(demandeActive)
                .prochainsCreneaux(prochains)
                .seanceAEvaluer(aEvaluer)
                .seancesEvaluees(evaluees)
                .activiteMensuelle(activiteMensuelle)
                .repartitionSecteurs(repartitionSecteurs)
                .build();
    }

    @Override
    public MeceneDashboardResponse getMeceneDashboard() {
        List<Eleve> eleves = eleveRepository.findAll();
        List<Rencontre> rencontres = rencontreRepository.findAll();
        long intervenantsCount = intervenantRepository.count();

        long withBilan = eleves.stream()
                .filter(e -> e.getBilanSeance() != null && !e.getBilanSeance().isBlank())
                .count();
        int tauxPct = eleves.isEmpty() ? 0 : (int) Math.round((withBilan * 100.0) / eleves.size());

        Map<String, int[]> secMap = new HashMap<>();
        for (Rencontre r : rencontres) {
            String sec = r.getSecteur() != null ? r.getSecteur() : "Autre";
            int[] arr = secMap.computeIfAbsent(sec, k -> new int[]{0, 0});
            arr[0] += 1;
            arr[1] += r.getNombrePlaces() != null ? r.getNombrePlaces() : 0;
        }
        int totalStudents = Math.max(1, secMap.values().stream().mapToInt(a -> a[1]).sum());
        List<MeceneDashboardResponse.SectorImpactItem> repartition = secMap.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue()[1], a.getValue()[1]))
                .map(entry -> MeceneDashboardResponse.SectorImpactItem.builder()
                        .sector(entry.getKey())
                        .sessions(entry.getValue()[0])
                        .students(entry.getValue()[1])
                        .pct((int) Math.round((entry.getValue()[1] * 100.0) / totalStudents))
                        .build())
                .toList();

        return MeceneDashboardResponse.builder()
                .jeunesAccompagnes(eleves.size())
                .seancesRealisees(rencontres.size())
                .intervenantsMobilises(intervenantsCount)
                .tauxSuivisCompletesPct(tauxPct)
                .repartitionSecteurs(repartition)
                .dernieresRencontres(rencontres.stream().map(RencontreResponse::from).toList())
                .build();
    }
}
