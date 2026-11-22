package com.maister.tisseursdedestin.features.dashboard.dto.response;

import com.maister.tisseursdedestin.features.ecole.dto.response.EcoleResponse;
import com.maister.tisseursdedestin.features.eleve.dto.response.EleveResponse;
import com.maister.tisseursdedestin.features.rencontre.dto.response.RencontreResponse;
import lombok.Builder;

import java.util.List;

@Builder
public record EcoleDashboardResponse(
        EcoleResponse ecole,
        long totalEleves,
        long elevesAvecAccord,
        long elevesEnAttenteAccord,
        List<RencontreResponse> prochainesRencontres,
        List<EleveResponse> derniersRetours
) {
}
