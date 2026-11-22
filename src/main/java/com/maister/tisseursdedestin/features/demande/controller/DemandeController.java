package com.maister.tisseursdedestin.features.demande.controller;

import com.maister.tisseursdedestin.features.demande.dto.request.DemandeRequest;
import com.maister.tisseursdedestin.features.demande.dto.response.DemandeResponse;
import com.maister.tisseursdedestin.features.demande.service.DemandeService;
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
@RequestMapping("/api/demandes")
@RequiredArgsConstructor
@Tag(name = "Demandes", description = "API pour la gestion des demandes de rencontres")
public class DemandeController {

    private final DemandeService demandeService;

    @PostMapping
    @Operation(summary = "Créer une demande de rencontre")
    public ResponseEntity<DemandeResponse> create(@RequestBody @Valid DemandeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(demandeService.create(request));
    }

    @GetMapping
    @Operation(summary = "Lister les demandes avec pagination")
    public ResponseEntity<Page<DemandeResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(demandeService.getAll(page, size));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister toutes les demandes sans pagination")
    public ResponseEntity<List<DemandeResponse>> getAllUnpaged() {
        return ResponseEntity.ok(demandeService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une demande par son ID")
    public ResponseEntity<DemandeResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(demandeService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une demande")
    public ResponseEntity<DemandeResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid DemandeRequest request) {
        return ResponseEntity.ok(demandeService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une demande")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        demandeService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Demande supprimée avec succès !"));
    }
}
