package com.maister.tisseursdedestin.features.jerejef.controller;

import com.maister.tisseursdedestin.features.jerejef.dto.request.CarteJerejefRequest;
import com.maister.tisseursdedestin.features.jerejef.dto.response.CarteJerejefResponse;
import com.maister.tisseursdedestin.features.jerejef.service.CarteJerejefService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cartes-jerejef")
@RequiredArgsConstructor
@Tag(name = "Cartes Jërëjëf", description = "Mur de Gratitude : mercis des classes aux intervenants")
public class CarteJerejefController {

    private final CarteJerejefService service;

    @PostMapping
    @Operation(summary = "Envoyer une Carte Jërëjëf à un intervenant")
    public ResponseEntity<CarteJerejefResponse> create(@RequestBody @Valid CarteJerejefRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister toutes les cartes (la plus récente en premier)")
    public ResponseEntity<List<CarteJerejefResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/intervenant")
    @Operation(summary = "Lister les cartes reçues par un intervenant")
    public ResponseEntity<List<CarteJerejefResponse>> getByIntervenant(@RequestParam String nom) {
        return ResponseEntity.ok(service.getByIntervenant(nom));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer une carte par son ID (page publique partageable)")
    public ResponseEntity<CarteJerejefResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer une carte")
    public ResponseEntity<Map<String, String>> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(Map.of("message", "Carte Jërëjëf supprimée avec succès !"));
    }
}
