package com.maister.tisseursdedestin.features.evaluation.controller;

import com.maister.tisseursdedestin.features.evaluation.dto.request.EvaluationRequest;
import com.maister.tisseursdedestin.features.evaluation.dto.response.EvaluationResponse;
import com.maister.tisseursdedestin.features.evaluation.service.EvaluationService;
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
@RequestMapping("/api/evaluations")
@RequiredArgsConstructor
@Tag(name = "Évaluations", description = "API pour la gestion des évaluations de rencontres")
public class EvaluationController {

    private final EvaluationService evaluationService;

    @PostMapping
    @Operation(summary = "Enregistrer une évaluation")
    public ResponseEntity<EvaluationResponse> create(@RequestBody @Valid EvaluationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(evaluationService.create(request));
    }

    @GetMapping
    @Operation(summary = "Lister les évaluations avec pagination")
    public ResponseEntity<Page<EvaluationResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(evaluationService.getAll(page, size));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister toutes les évaluations sans pagination")
    public ResponseEntity<List<EvaluationResponse>> getAllUnpaged() {
        return ResponseEntity.ok(evaluationService.getAll());
    }

    @GetMapping("/eleve/{eleveId}")
    @Operation(summary = "Lister les évaluations d'un élève")
    public ResponseEntity<List<EvaluationResponse>> getByEleveId(@PathVariable Long eleveId) {
        return ResponseEntity.ok(evaluationService.getByEleveId(eleveId));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une évaluation par son ID")
    public ResponseEntity<EvaluationResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(evaluationService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une évaluation")
    public ResponseEntity<EvaluationResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid EvaluationRequest request) {
        return ResponseEntity.ok(evaluationService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une évaluation")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        evaluationService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Évaluation supprimée avec succès !"));
    }
}
