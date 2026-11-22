package com.maister.tisseursdedestin.features.dashboard.controller;

import com.maister.tisseursdedestin.features.dashboard.dto.response.EcoleDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.dto.response.FondationDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.dto.response.IntervenantDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.dto.response.MeceneDashboardResponse;
import com.maister.tisseursdedestin.features.dashboard.service.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Tag(name = "Dashboard", description = "Endpoints dédiés aux tableaux de bord par rôle")
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/fondation")
    @Operation(summary = "Données du tableau de bord Fondation M (Admin)")
    public ResponseEntity<FondationDashboardResponse> getFondationDashboard() {
        return ResponseEntity.ok(dashboardService.getFondationDashboard());
    }

    @GetMapping("/ecole")
    @Operation(summary = "Données du tableau de bord Institution scolaire")
    public ResponseEntity<EcoleDashboardResponse> getEcoleDashboard(
            @RequestParam(required = false) String email) {
        return ResponseEntity.ok(dashboardService.getEcoleDashboard(email));
    }

    @GetMapping("/intervenant")
    @Operation(summary = "Données du tableau de bord Intervenant")
    public ResponseEntity<IntervenantDashboardResponse> getIntervenantDashboard(
            @RequestParam(required = false) String email) {
        return ResponseEntity.ok(dashboardService.getIntervenantDashboard(email));
    }

    @GetMapping("/mecene")
    @Operation(summary = "Données du tableau de bord Mécène (lecture seule)")
    public ResponseEntity<MeceneDashboardResponse> getMeceneDashboard() {
        return ResponseEntity.ok(dashboardService.getMeceneDashboard());
    }
}
