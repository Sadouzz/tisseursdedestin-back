package com.maister.tisseursdedestin.features.dashboard.dto.response;

import com.maister.tisseursdedestin.features.demande.dto.response.DemandeResponse;
import com.maister.tisseursdedestin.features.disponibilite.dto.response.DisponibiliteResponse;
import com.maister.tisseursdedestin.features.intervenant.dto.response.IntervenantResponse;
import lombok.Builder;

import java.util.List;

@Builder
public record IntervenantDashboardResponse(
        IntervenantResponse intervenant,
        DemandeResponse demandeActive,
        List<DisponibiliteResponse> prochainsCreneaux,
        DisponibiliteResponse seanceAEvaluer,
        List<DisponibiliteResponse> seancesEvaluees,
        List<MonthlyCountItem> activiteMensuelle,
        List<SectorStatItem> repartitionSecteurs
) {
    @Builder
    public record MonthlyCountItem(String label, int value, int heightPx) {
    }

    @Builder
    public record SectorStatItem(String name, int value, int pct, boolean primary) {
    }
}
