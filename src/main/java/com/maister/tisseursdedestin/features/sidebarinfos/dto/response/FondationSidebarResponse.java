package com.maister.tisseursdedestin.features.sidebarinfos.dto.response;

import lombok.Builder;

@Builder
public record FondationSidebarResponse(
        long ecolesCount,
        long intervenantsCount,
        long elevesCount,
        long creneauxCount,
        long demandesCount,
        long seancesCount
) {
}
