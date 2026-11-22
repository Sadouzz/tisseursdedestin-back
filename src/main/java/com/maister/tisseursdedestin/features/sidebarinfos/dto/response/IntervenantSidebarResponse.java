package com.maister.tisseursdedestin.features.sidebarinfos.dto.response;

import lombok.Builder;

@Builder
public record IntervenantSidebarResponse(
        String intervenantNom,
        String entreprise,
        String secteur,
        long creneauxLibresCount,
        long demandesEnAttenteCount
) {
}
