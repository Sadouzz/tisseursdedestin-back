package com.maister.tisseursdedestin.features.fil.controller;

import com.maister.tisseursdedestin.features.fil.dto.request.PublicationRequest;
import com.maister.tisseursdedestin.features.fil.dto.response.PublicationResponse;
import com.maister.tisseursdedestin.features.fil.service.PublicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/publications")
@RequiredArgsConstructor
@Tag(name = "Fil d'actualité", description = "Réalisations, cartes Jërëjëf partagées, événements et mises en avant")
public class PublicationController {

    private final PublicationService service;

    @GetMapping
    @Operation(summary = "Fil d'actualité (épinglées d'abord, puis les plus récentes)")
    public ResponseEntity<List<PublicationResponse>> feed() {
        return ResponseEntity.ok(service.getFeed());
    }

    @PostMapping
    @Operation(summary = "Publier dans le fil")
    public ResponseEntity<PublicationResponse> create(@RequestBody @Valid PublicationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(request));
    }

    @PostMapping("/{id}/reaction")
    @Operation(summary = "Ajouter ou retirer sa réaction « Jërëjëf »")
    public ResponseEntity<PublicationResponse> react(@PathVariable Long id) {
        return ResponseEntity.ok(service.toggleReaction(id));
    }

    @PatchMapping("/{id}/epingle")
    @Operation(summary = "Épingler / désépingler (Fondation)")
    public ResponseEntity<PublicationResponse> pin(@PathVariable Long id) {
        return ResponseEntity.ok(service.toggleEpingle(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer sa publication (ou n'importe laquelle pour la Fondation)")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
