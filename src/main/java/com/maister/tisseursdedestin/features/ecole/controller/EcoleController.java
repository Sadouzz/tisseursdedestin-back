package com.maister.tisseursdedestin.features.ecole.controller;

import com.maister.tisseursdedestin.features.auth.dto.response.AuthResponse;
import com.maister.tisseursdedestin.features.ecole.dto.request.EcoleActivationRequest;
import com.maister.tisseursdedestin.features.ecole.dto.request.EcoleRequest;
import com.maister.tisseursdedestin.features.ecole.dto.response.EcoleResponse;
import com.maister.tisseursdedestin.features.ecole.service.EcoleService;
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
@RequestMapping("/api/ecoles")
@RequiredArgsConstructor
@Tag(name = "Écoles", description = "API pour la gestion des institutions scolaires")
public class EcoleController {

    private final EcoleService ecoleService;

    @PostMapping
    @Operation(summary = "Créer une école")
    public ResponseEntity<EcoleResponse> create(@RequestBody @Valid EcoleRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ecoleService.create(request));
    }

    @GetMapping
    @Operation(summary = "Lister les écoles avec pagination")
    public ResponseEntity<Page<EcoleResponse>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(ecoleService.getAll(page, size));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister toutes les écoles sans pagination")
    public ResponseEntity<List<EcoleResponse>> getAllUnpaged() {
        return ResponseEntity.ok(ecoleService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une école par son ID")
    public ResponseEntity<EcoleResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ecoleService.getById(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour une école")
    public ResponseEntity<EcoleResponse> update(
            @PathVariable Long id,
            @RequestBody @Valid EcoleRequest request) {
        return ResponseEntity.ok(ecoleService.update(id, request));
    }

    @PostMapping("/{id}/generer-invitation")
    @Operation(summary = "Générer ou régénérer un lien d'invitation unique pour un établissement")
    public ResponseEntity<EcoleResponse> genererInvitation(@PathVariable Long id) {
        return ResponseEntity.ok(ecoleService.genererInvitation(id));
    }

    @GetMapping("/invitation/{token}")
    @Operation(summary = "Vérifier un jeton d'invitation et récupérer les informations de l'établissement")
    public ResponseEntity<EcoleResponse> getByInvitationToken(@PathVariable String token) {
        return ResponseEntity.ok(ecoleService.getByInvitationToken(token));
    }

    @PostMapping("/invitation/{token}/activer")
    @Operation(summary = "Activer le compte établissement (crée l'utilisateur ROLE_ECOLE et retourne un JWT)")
    public ResponseEntity<AuthResponse> activerCompte(
            @PathVariable String token,
            @RequestBody @Valid EcoleActivationRequest request) {
        return ResponseEntity.ok(ecoleService.activerCompte(token, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une école")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        ecoleService.delete(id);
        return ResponseEntity.ok(Map.of("message", "École supprimée avec succès !"));
    }
}
