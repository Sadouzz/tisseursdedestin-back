package com.maister.tisseursdedestin.features.impact.service;

import com.maister.tisseursdedestin.features.ecole.data.entity.Ecole;
import com.maister.tisseursdedestin.features.ecole.repository.EcoleRepository;
import com.maister.tisseursdedestin.features.impact.dto.ImpactStatsResponse;
import com.maister.tisseursdedestin.features.impact.dto.ImpactStatsResponse.Kpis;
import com.maister.tisseursdedestin.features.impact.dto.ImpactStatsResponse.MoisPoint;
import com.maister.tisseursdedestin.features.impact.dto.ImpactStatsResponse.Options;
import com.maister.tisseursdedestin.features.impact.dto.ImpactStatsResponse.Segment;
import com.maister.tisseursdedestin.features.intervenant.data.entity.Intervenant;
import com.maister.tisseursdedestin.features.intervenant.repository.IntervenantRepository;
import com.maister.tisseursdedestin.features.rencontre.data.entity.Rencontre;
import com.maister.tisseursdedestin.features.rencontre.data.enums.StatutRencontre;
import com.maister.tisseursdedestin.features.rencontre.repository.RencontreRepository;
import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.features.user.data.enums.Role;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.text.Normalizer;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class ImpactStatsService {

    private static final String[] MOIS_COURTS = {
            "Janv.", "Févr.", "Mars", "Avr.", "Mai", "Juin",
            "Juil.", "Août", "Sept.", "Oct.", "Nov.", "Déc."
    };
    private static final String NON_PRECISE = "Non précisé";

    private final RencontreRepository rencontreRepository;
    private final EcoleRepository ecoleRepository;
    private final IntervenantRepository intervenantRepository;

    /**
     * @param mois    fenêtre glissante en mois (0 = depuis la première séance)
     * @param ville   filtre ville de l'école (optionnel)
     * @param secteur filtre secteur métier (optionnel)
     * @param ecole   filtre établissement (ignoré pour le rôle ÉCOLE)
     */
    public ImpactStatsResponse getStats(int mois, String ville, String secteur, String ecole) {
        User user = currentUser();
        Role role = user != null ? user.getRole() : null;
        List<Ecole> ecoles = ecoleRepository.findAll();
        LocalDate today = LocalDate.now();

        // 1. Séances ayant réellement touché des jeunes : terminées, ou validées et déjà passées.
        List<Rencontre> realisees = rencontreRepository.findAll().stream()
                .filter(r -> r.getDate() != null)
                .filter(r -> r.getStatutValidation() == StatutRencontre.TERMINEE
                        || (r.getStatutValidation() == StatutRencontre.VALIDEE && !r.getDate().isAfter(today)))
                .toList();

        // 2. Périmètre selon le rôle.
        String perimetre;
        List<Rencontre> scope;
        if (role == Role.ECOLE) {
            Ecole mine = findEcole(user, ecoles);
            perimetre = mine != null ? mine.getNom() : "Mon établissement";
            scope = mine == null ? List.of()
                    : realisees.stream().filter(r -> sameSchool(r.getEcoleNom(), mine.getNom())).toList();
        } else if (role == Role.INTERVENANT) {
            Intervenant me = findIntervenant(user);
            String prenom = me != null ? me.getPrenom() : user.getFirstName();
            String nom = me != null ? me.getNom() : user.getLastName();
            perimetre = (prenom + " " + nom).trim();
            scope = realisees.stream().filter(r -> speakerMatches(r.getIntervenantNom(), prenom, nom)).toList();
        } else {
            perimetre = "Tout le réseau";
            scope = realisees;
        }

        Function<Rencontre, String> villeOf = r -> ecoles.stream()
                .filter(e -> sameSchool(r.getEcoleNom(), e.getNom()))
                .map(Ecole::getVille)
                .filter(v -> v != null && !v.isBlank())
                .map(String::trim)
                .findFirst()
                .orElse(NON_PRECISE);
        Function<Rencontre, String> secteurOf = r ->
                r.getSecteur() != null && !r.getSecteur().isBlank() ? r.getSecteur().trim() : NON_PRECISE;

        boolean filtreEcole = role != Role.ECOLE;
        Options options = new Options(
                distinctSorted(scope.stream().map(villeOf)),
                distinctSorted(scope.stream().map(secteurOf)),
                filtreEcole ? distinctSorted(scope.stream().map(Rencontre::getEcoleNom)) : List.of(),
                filtreEcole);

        // 3. Filtres : période, ville, secteur, école.
        YearMonth fin = YearMonth.from(today);
        YearMonth debut = mois > 0
                ? fin.minusMonths(mois - 1L)
                : scope.stream().map(r -> YearMonth.from(r.getDate())).min(Comparator.naturalOrder()).orElse(fin);
        List<Rencontre> filtered = scope.stream()
                .filter(r -> !YearMonth.from(r.getDate()).isBefore(debut))
                .filter(r -> isBlank(ville) || villeOf.apply(r).equalsIgnoreCase(ville.trim()))
                .filter(r -> isBlank(secteur) || secteurOf.apply(r).equalsIgnoreCase(secteur.trim()))
                .filter(r -> !filtreEcole || isBlank(ecole) || sameSchool(r.getEcoleNom(), ecole))
                .toList();

        // 4. Agrégats.
        Segment total = aggregate("total", filtered);
        long nbEcoles = filtered.stream().map(Rencontre::getEcoleNom).filter(Objects::nonNull)
                .map(ImpactStatsService::normalizeName).distinct().count();
        Kpis kpis = new Kpis(total.filles() + total.garcons() + total.nonRenseigne(),
                total.filles(), total.garcons(), total.nonRenseigne(), total.seances(), nbEcoles);

        Map<YearMonth, List<Rencontre>> parMois = filtered.stream()
                .collect(Collectors.groupingBy(r -> YearMonth.from(r.getDate())));
        List<MoisPoint> evolution = new ArrayList<>();
        for (YearMonth m = debut; !m.isAfter(fin); m = m.plusMonths(1)) {
            Segment s = aggregate(m.toString(), parMois.getOrDefault(m, List.of()));
            String label = MOIS_COURTS[m.getMonthValue() - 1] + " " + String.valueOf(m.getYear()).substring(2);
            evolution.add(new MoisPoint(m.toString(), label, s.filles(), s.garcons(), s.nonRenseigne(), s.seances()));
        }

        return new ImpactStatsResponse(perimetre, kpis, evolution,
                breakdown(filtered, secteurOf), breakdown(filtered, villeOf), options);
    }

    /** [filles, garçons, non renseigné] pour une séance ; le reste des places non ventilées compte en « non renseigné ». */
    private static long[] counts(Rencontre r) {
        long f = r.getNombreFilles() != null ? Math.max(0, r.getNombreFilles()) : 0;
        long g = r.getNombreGarcons() != null ? Math.max(0, r.getNombreGarcons()) : 0;
        long total = r.getNombrePlaces() != null ? Math.max(0, r.getNombrePlaces()) : 0;
        return new long[]{f, g, Math.max(0, total - f - g)};
    }

    private static Segment aggregate(String label, List<Rencontre> list) {
        long f = 0, g = 0, n = 0;
        for (Rencontre r : list) {
            long[] c = counts(r);
            f += c[0];
            g += c[1];
            n += c[2];
        }
        return new Segment(label, f, g, n, list.size());
    }

    private static List<Segment> breakdown(List<Rencontre> list, Function<Rencontre, String> key) {
        return list.stream()
                .collect(Collectors.groupingBy(key, TreeMap::new, Collectors.toList()))
                .entrySet().stream()
                .map(e -> aggregate(e.getKey(), e.getValue()))
                .sorted(Comparator.comparingLong((Segment s) -> s.filles() + s.garcons() + s.nonRenseigne()).reversed())
                .toList();
    }

    private static List<String> distinctSorted(Stream<String> values) {
        return values.filter(v -> v != null && !v.isBlank()).map(String::trim)
                .collect(Collectors.toCollection(() -> new TreeSet<>(String.CASE_INSENSITIVE_ORDER)))
                .stream().toList();
    }

    private Ecole findEcole(User user, List<Ecole> ecoles) {
        return ecoles.stream()
                .filter(e -> e.getEmailContact() != null && e.getEmailContact().equalsIgnoreCase(user.getEmail()))
                .findFirst()
                .orElseGet(() -> {
                    String full = normalizeName(user.getFirstName() + " " + user.getLastName());
                    return ecoles.stream()
                            .filter(e -> normalizeName(e.getNomReferent()).equals(full))
                            .findFirst().orElse(null);
                });
    }

    private Intervenant findIntervenant(User user) {
        List<Intervenant> all = intervenantRepository.findAll();
        return all.stream()
                .filter(i -> i.getEmail() != null && i.getEmail().equalsIgnoreCase(user.getEmail()))
                .findFirst()
                .orElseGet(() -> all.stream()
                        .filter(i -> normalizeName(i.getPrenom()).equals(normalizeName(user.getFirstName()))
                                && normalizeName(i.getNom()).equals(normalizeName(user.getLastName())))
                        .findFirst().orElse(null));
    }

    private static User currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return auth != null && auth.getPrincipal() instanceof User u ? u : null;
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private static String normalizeName(String raw) {
        if (raw == null) return "";
        return Normalizer.normalize(raw, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "")
                .toLowerCase()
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
