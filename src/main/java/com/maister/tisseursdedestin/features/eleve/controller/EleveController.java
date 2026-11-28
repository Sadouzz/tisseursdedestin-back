package com.maister.tisseursdedestin.features.eleve.controller;

import com.maister.tisseursdedestin.features.eleve.dto.request.EleveRequest;
import com.maister.tisseursdedestin.features.eleve.dto.response.EleveResponse;
import com.maister.tisseursdedestin.features.eleve.service.EleveService;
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
@RequestMapping("/api/eleves")
@RequiredArgsConstructor
@Tag(name = "Élèves", description = "API pour la gestion des élèves (sans compte)")
public class EleveController {

    private final EleveService eleveService;

    @PostMapping
    @Operation(summary = "Inscrire un élève")
    public ResponseEntity<EleveResponse> create(@RequestBody @Valid EleveRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eleveService.create(request));
    }

    @PostMapping("/batch")
    @Operation(summary = "Importer un lot d'élèves (Excel / CSV)")
    public ResponseEntity<List<EleveResponse>> createBatch(@RequestBody List<@Valid EleveRequest> requests) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eleveService.createBatch(requests));
    }

    @GetMapping
    @Operation(summary = "Lister les élèves avec pagination")
    public ResponseEntity<Page<EleveResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(eleveService.getAll(page, size));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister tous les élèves sans pagination")
    public ResponseEntity<List<EleveResponse>> getAllUnpaged() {
        return ResponseEntity.ok(eleveService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un élève par son ID")
    public ResponseEntity<EleveResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(eleveService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un élève")
    public ResponseEntity<EleveResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid EleveRequest request) {
        return ResponseEntity.ok(eleveService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un élève")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        eleveService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Élève supprimé avec succès !"));
    }
}
