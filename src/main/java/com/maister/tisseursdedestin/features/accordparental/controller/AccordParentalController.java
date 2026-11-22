package com.maister.tisseursdedestin.features.accordparental.controller;

import com.maister.tisseursdedestin.features.accordparental.dto.request.AccordParentalRequest;
import com.maister.tisseursdedestin.features.accordparental.dto.response.AccordParentalResponse;
import com.maister.tisseursdedestin.features.accordparental.service.AccordParentalService;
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
@RequestMapping("/api/accords-parentaux")
@RequiredArgsConstructor
@Tag(name = "Accords parentaux", description = "API pour la gestion des accords parentaux")
public class AccordParentalController {

    private final AccordParentalService accordParentalService;

    @PostMapping
    @Operation(summary = "Enregistrer un accord parental")
    public ResponseEntity<AccordParentalResponse> create(@RequestBody @Valid AccordParentalRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(accordParentalService.create(request));
    }

    @GetMapping
    @Operation(summary = "Lister les accords parentaux avec pagination")
    public ResponseEntity<Page<AccordParentalResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(accordParentalService.getAll(page, size));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister tous les accords parentaux sans pagination")
    public ResponseEntity<List<AccordParentalResponse>> getAllUnpaged() {
        return ResponseEntity.ok(accordParentalService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un accord parental par son ID")
    public ResponseEntity<AccordParentalResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(accordParentalService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un accord parental")
    public ResponseEntity<AccordParentalResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid AccordParentalRequest request) {
        return ResponseEntity.ok(accordParentalService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un accord parental")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        accordParentalService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Accord parental supprimé avec succès !"));
    }
}
