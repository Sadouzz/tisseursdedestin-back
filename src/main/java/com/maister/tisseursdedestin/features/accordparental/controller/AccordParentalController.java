package com.maister.tisseursdedestin.features.accordparental.controller;

import com.maister.tisseursdedestin.features.accordparental.dto.request.AccordParentalRequest;
import com.maister.tisseursdedestin.features.accordparental.dto.request.ParentSignatureRequest;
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

    @GetMapping("/eleve/{eleveId}")
    @Operation(summary = "Récupérer l'accord parental d'un élève")
    public ResponseEntity<AccordParentalResponse> getByEleveId(@PathVariable Long eleveId) {
        return ResponseEntity.ok(accordParentalService.getByEleveId(eleveId));
    }

    @PutMapping("/eleve/{eleveId}")
    @Operation(summary = "Créer ou mettre à jour l'accord parental d'un élève et synchroniser son consentement")
    public ResponseEntity<AccordParentalResponse> upsertForEleve(
            @PathVariable Long eleveId,
            @RequestBody @Valid AccordParentalRequest request) {
        return ResponseEntity.ok(accordParentalService.upsertForEleve(eleveId, request));
    }

    @PostMapping("/eleve/{eleveId}/lien-signature")
    @Operation(summary = "Générer ou récupérer le lien de signature en ligne pour le parent d'un élève")
    public ResponseEntity<AccordParentalResponse> genererLienSignature(
            @PathVariable Long eleveId,
            @RequestParam(required = false) String ecoleNom) {
        return ResponseEntity.ok(accordParentalService.genererLienSignature(eleveId, ecoleNom));
    }

    @GetMapping("/signature/{token}")
    @Operation(summary = "Consulter une demande d'accord parental depuis le lien parent public")
    public ResponseEntity<AccordParentalResponse> getBySignToken(@PathVariable String token) {
        return ResponseEntity.ok(accordParentalService.getBySignToken(token));
    }

    @PostMapping("/signature/{token}")
    @Operation(summary = "Signer ou refuser un accord parental en ligne en tant que parent")
    public ResponseEntity<AccordParentalResponse> signerParParent(
            @PathVariable String token,
            @RequestBody @Valid ParentSignatureRequest request) {
        return ResponseEntity.ok(accordParentalService.signerParParent(token, request));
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
