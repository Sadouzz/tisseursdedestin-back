package com.maister.tisseursdedestin.features.disponibilite.controller;

import com.maister.tisseursdedestin.features.disponibilite.dto.request.DisponibiliteRequest;
import com.maister.tisseursdedestin.features.disponibilite.dto.response.DisponibiliteResponse;
import com.maister.tisseursdedestin.features.disponibilite.service.DisponibiliteService;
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
@RequestMapping("/api/disponibilites")
@RequiredArgsConstructor
@Tag(name = "Disponibilités", description = "API pour la gestion des créneaux de disponibilité")
public class DisponibiliteController {

    private final DisponibiliteService disponibiliteService;

    @PostMapping
    @Operation(summary = "Publier une disponibilité")
    public ResponseEntity<DisponibiliteResponse> create(@RequestBody @Valid DisponibiliteRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(disponibiliteService.create(request));
    }

    @GetMapping
    @Operation(summary = "Lister les disponibilités avec pagination")
    public ResponseEntity<Page<DisponibiliteResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(disponibiliteService.getAll(page, size));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister toutes les disponibilités sans pagination")
    public ResponseEntity<List<DisponibiliteResponse>> getAllUnpaged() {
        return ResponseEntity.ok(disponibiliteService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une disponibilité par son ID")
    public ResponseEntity<DisponibiliteResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(disponibiliteService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une disponibilité")
    public ResponseEntity<DisponibiliteResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid DisponibiliteRequest request) {
        return ResponseEntity.ok(disponibiliteService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une disponibilité")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        disponibiliteService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Disponibilité supprimée avec succès !"));
    }
}
