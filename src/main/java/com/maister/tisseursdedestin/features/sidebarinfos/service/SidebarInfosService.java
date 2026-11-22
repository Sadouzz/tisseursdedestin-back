package com.maister.tisseursdedestin.features.sidebarinfos.service;

import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.EcoleSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.FondationSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.IntervenantSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.MeceneSidebarResponse;

public interface SidebarInfosService {
    FondationSidebarResponse getFondationSidebar();
    EcoleSidebarResponse getEcoleSidebar(String email);
    IntervenantSidebarResponse getIntervenantSidebar(String email);
    MeceneSidebarResponse getMeceneSidebar();
}
