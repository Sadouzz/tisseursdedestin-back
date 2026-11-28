package com.maister.tisseursdedestin.features.intervenant.controller;

import com.maister.tisseursdedestin.features.intervenant.dto.request.IntervenantBatchRequest;
import com.maister.tisseursdedestin.features.intervenant.dto.request.IntervenantRequest;
import com.maister.tisseursdedestin.features.intervenant.dto.response.IntervenantResponse;
import com.maister.tisseursdedestin.features.intervenant.service.IntervenantService;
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
@RequestMapping("/api/intervenants")
@RequiredArgsConstructor
@Tag(name = "Intervenants", description = "API pour la gestion des professionnels intervenants")
public class IntervenantController {

    private final IntervenantService intervenantService;

    @PostMapping
    @Operation(summary = "Créer un intervenant")
    public ResponseEntity<IntervenantResponse> create(@RequestBody @Valid IntervenantRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(intervenantService.create(request));
    }

    @PostMapping("/entreprise-batch")
    @Operation(summary = "Ajouter plusieurs intervenants rattachés à une même entreprise")
    public ResponseEntity<List<IntervenantResponse>> createBatchForEntreprise(
            @RequestBody @Valid IntervenantBatchRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(intervenantService.createBatchForEntreprise(request));
    }

    @GetMapping
    @Operation(summary = "Lister les intervenants avec pagination")
    public ResponseEntity<Page<IntervenantResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(intervenantService.getAll(page, size));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister tous les intervenants sans pagination")
    public ResponseEntity<List<IntervenantResponse>> getAllUnpaged() {
        return ResponseEntity.ok(intervenantService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un intervenant par son ID")
    public ResponseEntity<IntervenantResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(intervenantService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un intervenant")
    public ResponseEntity<IntervenantResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid IntervenantRequest request) {
        return ResponseEntity.ok(intervenantService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un intervenant")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        intervenantService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Intervenant supprimé avec succès !"));
    }
}
