package com.maister.tisseursdedestin.features.dashboard.dto.response;

import com.maister.tisseursdedestin.features.rencontre.dto.response.RencontreResponse;
import lombok.Builder;

import java.util.List;

@Builder
public record MeceneDashboardResponse(
        long jeunesAccompagnes,
        long seancesRealisees,
        long intervenantsMobilises,
        int tauxSuivisCompletesPct,
        List<SectorImpactItem> repartitionSecteurs,
        List<RencontreResponse> dernieresRencontres
) {
    @Builder
    public record SectorImpactItem(String sector, int sessions, int students, int pct) {
    }
}
