package com.maister.tisseursdedestin.features.sidebarinfos.dto.response;

import lombok.Builder;

@Builder
public record MeceneSidebarResponse(
        long seancesFinanceesCount,
        long jeunesAccompagnesCount
) {
}
