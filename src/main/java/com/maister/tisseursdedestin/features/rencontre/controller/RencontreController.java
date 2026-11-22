package com.maister.tisseursdedestin.features.rencontre.controller;

import com.maister.tisseursdedestin.features.rencontre.dto.request.RencontreRequest;
import com.maister.tisseursdedestin.features.rencontre.dto.response.RencontreResponse;
import com.maister.tisseursdedestin.features.rencontre.service.RencontreService;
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
@RequestMapping("/api/rencontres")
@RequiredArgsConstructor
@Tag(name = "Rencontres", description = "API pour la gestion des rencontres")
public class RencontreController {

    private final RencontreService rencontreService;

    @PostMapping
    @Operation(summary = "Créer une rencontre")
    public ResponseEntity<RencontreResponse> create(@RequestBody @Valid RencontreRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(rencontreService.create(request));
    }

    @GetMapping
    @Operation(summary = "Lister les rencontres avec pagination")
    public ResponseEntity<Page<RencontreResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(rencontreService.getAll(page, size));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister toutes les rencontres sans pagination")
    public ResponseEntity<List<RencontreResponse>> getAllUnpaged() {
        return ResponseEntity.ok(rencontreService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une rencontre par son ID")
    public ResponseEntity<RencontreResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(rencontreService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une rencontre")
    public ResponseEntity<RencontreResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid RencontreRequest request) {
        return ResponseEntity.ok(rencontreService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une rencontre")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        rencontreService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Rencontre supprimée avec succès !"));
    }
}
