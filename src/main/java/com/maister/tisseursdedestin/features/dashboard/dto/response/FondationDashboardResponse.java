package com.maister.tisseursdedestin.features.dashboard.dto.response;

import com.maister.tisseursdedestin.features.demande.dto.response.DemandeResponse;
import com.maister.tisseursdedestin.features.ecole.dto.response.EcoleResponse;
import com.maister.tisseursdedestin.features.intervenant.dto.response.IntervenantResponse;
import com.maister.tisseursdedestin.features.rencontre.dto.response.RencontreResponse;
import lombok.Builder;

import java.util.List;

@Builder
public record FondationDashboardResponse(
        long totalEcoles,
        long ecolesValidees,
        long totalIntervenants,
        long intervenantsValides,
        long totalRencontres,
        long rencontresValidees,
        long totalEleves,
        long elevesAvecAccord,
        long totalDemandes,
        long demandesEnAttente,
        List<EcoleResponse> ecoles,
        List<IntervenantResponse> intervenants,
        List<RencontreResponse> rencontres,
        List<DemandeResponse> demandes
) {
}
