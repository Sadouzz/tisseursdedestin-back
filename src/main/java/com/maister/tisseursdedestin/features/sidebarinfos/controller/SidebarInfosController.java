package com.maister.tisseursdedestin.features.sidebarinfos.controller;

import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.EcoleSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.FondationSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.IntervenantSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.dto.response.MeceneSidebarResponse;
import com.maister.tisseursdedestin.features.sidebarinfos.service.SidebarInfosService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/sidebar-infos")
@RequiredArgsConstructor
@Tag(name = "SidebarInfos", description = "Informations et compteurs de la barre latérale par rôle")
public class SidebarInfosController {

    private final SidebarInfosService sidebarInfosService;

    @GetMapping("/fondation")
    @Operation(summary = "Compteurs de la sidebar Fondation M")
    public ResponseEntity<FondationSidebarResponse> getFondationSidebar() {
        return ResponseEntity.ok(sidebarInfosService.getFondationSidebar());
    }

    @GetMapping("/ecole")
    @Operation(summary = "Compteurs de la sidebar École")
    public ResponseEntity<EcoleSidebarResponse> getEcoleSidebar(
            @RequestParam(required = false) String email) {
        return ResponseEntity.ok(sidebarInfosService.getEcoleSidebar(email));
    }

    @GetMapping("/intervenant")
    @Operation(summary = "Compteurs de la sidebar Intervenant")
    public ResponseEntity<IntervenantSidebarResponse> getIntervenantSidebar(
            @RequestParam(required = false) String email) {
        return ResponseEntity.ok(sidebarInfosService.getIntervenantSidebar(email));
    }

    @GetMapping("/mecene")
    @Operation(summary = "Compteurs de la sidebar Mécène")
    public ResponseEntity<MeceneSidebarResponse> getMeceneSidebar() {
        return ResponseEntity.ok(sidebarInfosService.getMeceneSidebar());
    }
}
