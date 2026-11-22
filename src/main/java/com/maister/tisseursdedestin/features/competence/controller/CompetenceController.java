package com.maister.tisseursdedestin.features.competence.controller;

import com.maister.tisseursdedestin.features.competence.dto.request.CompetenceRequest;
import com.maister.tisseursdedestin.features.competence.dto.response.CompetenceResponse;
import com.maister.tisseursdedestin.features.competence.service.CompetenceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/competences")
@RequiredArgsConstructor
@Tag(name = "Compétences", description = "API pour la gestion des compétences à transmettre")
public class CompetenceController {

    private final CompetenceService competenceService;

    @PostMapping
    @Operation(summary = "Créer une compétence")
    public ResponseEntity<CompetenceResponse> create(@RequestBody @Valid CompetenceRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(competenceService.create(request));
    }

    @GetMapping
    @Operation(summary = "Lister les compétences avec pagination")
    public ResponseEntity<Page<CompetenceResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(competenceService.getAll(page, size));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister toutes les compétences sans pagination")
    public ResponseEntity<List<CompetenceResponse>> getAllUnpaged() {
        return ResponseEntity.ok(competenceService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une compétence par son ID")
    public ResponseEntity<CompetenceResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(competenceService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une compétence")
    public ResponseEntity<CompetenceResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid CompetenceRequest request) {
        return ResponseEntity.ok(competenceService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une compétence")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        competenceService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Compétence supprimée avec succès !"));
    }
}
