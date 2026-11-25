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

@RestController
@RequestMapping("/api/cartes-jerejef")
@RequiredArgsConstructor
@Tag(name = "Cartes Jërëjëf", description = "Rituel de gratitude des classes vers les mentors bénévoles")
public class CarteJerejefController {

    private final CarteJerejefService service;

    @PostMapping
    @Operation(summary = "Envoyer une Carte Jërëjëf illustrée à un intervenant")
    public ResponseEntity<CarteJerejefResponse> create(@RequestBody @Valid CarteJerejefRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister toutes les Cartes Jërëjëf")
    public ResponseEntity<List<CarteJerejefResponse>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/intervenant")
    @Operation(summary = "Lister les Cartes Jërëjëf reçues par un intervenant")
    public ResponseEntity<List<CarteJerejefResponse>> getByIntervenant(
            @RequestParam(required = false) String nom) {
        return ResponseEntity.ok(service.getByIntervenant(nom));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une Carte Jërëjëf publique par son identifiant (partage LinkedIn)")
    public ResponseEntity<CarteJerejefResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }
}
