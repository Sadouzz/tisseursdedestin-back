package com.maister.tisseursdedestin.features.impact.dto;

import java.util.List;

/**
 * Statistiques d'impact filtrables (personnes touchées, ventilation filles / garçons).
 * Le périmètre dépend du rôle connecté : une école ne voit que ses séances,
 * un intervenant que les siennes, la Fondation et les mécènes voient tout le réseau.
 */
public record ImpactStatsResponse(
        String perimetre,
        Kpis kpis,
        List<MoisPoint> evolution,
        List<Segment> parSecteur,
        List<Segment> parVille,
        Options options
) {
    public record Kpis(long personnesTouchees, long filles, long garcons, long nonRenseigne,
                       long seances, long ecoles) {}

    /** mois au format AAAA-MM ; label court lisible (ex. « Janv. 26 »). */
    public record MoisPoint(String mois, String label, long filles, long garcons,
                            long nonRenseigne, long seances) {}

    public record Segment(String label, long filles, long garcons, long nonRenseigne, long seances) {}

    /** Valeurs proposées dans les filtres, calculées sur le périmètre du rôle (avant filtrage). */
    public record Options(List<String> villes, List<String> secteurs, List<String> ecoles,
                          boolean filtreEcole) {}
}
