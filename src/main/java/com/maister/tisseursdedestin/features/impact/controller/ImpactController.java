package com.maister.tisseursdedestin.features.impact.controller;

import com.maister.tisseursdedestin.features.impact.dto.ImpactStatsResponse;
import com.maister.tisseursdedestin.features.impact.service.ImpactStatsService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/impact")
@RequiredArgsConstructor
@Tag(name = "Impact", description = "Statistiques d'impact filtrables, pour tous les rôles")
public class ImpactController {

    private final ImpactStatsService impactStatsService;

    @GetMapping("/stats")
    @Operation(summary = "Évolution des personnes touchées (filles / garçons), par secteur et par ville")
    public ResponseEntity<ImpactStatsResponse> getStats(
            @RequestParam(defaultValue = "12") int mois,
            @RequestParam(required = false) String ville,
            @RequestParam(required = false) String secteur,
            @RequestParam(required = false) String ecole) {
        return ResponseEntity.ok(impactStatsService.getStats(mois, ville, secteur, ecole));
    }
}
