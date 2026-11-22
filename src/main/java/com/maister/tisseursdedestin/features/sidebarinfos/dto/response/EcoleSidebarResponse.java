package com.maister.tisseursdedestin.features.sidebarinfos.dto.response;

import lombok.Builder;

@Builder
public record EcoleSidebarResponse(
        String ecoleNom,
        String ecoleVille,
        long totalEleves,
        long consentementsOk,
        long consentementsEnAttente,
        long seancesCount
) {
}
