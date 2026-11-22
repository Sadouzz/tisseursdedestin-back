package com.maister.tisseursdedestin.features.notification.controller;

import com.maister.tisseursdedestin.features.notification.dto.request.NotificationRequest;
import com.maister.tisseursdedestin.features.notification.dto.response.NotificationResponse;
import com.maister.tisseursdedestin.features.notification.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
@Tag(name = "Notifications", description = "Gestion des notifications par rôle")
public class NotificationController {

    private final NotificationService notificationService;

    @GetMapping
    @Operation(summary = "Lister les notifications pour un rôle")
    public ResponseEntity<List<NotificationResponse>> getByRole(
            @RequestParam(required = false) String role) {
        return ResponseEntity.ok(notificationService.getByRole(role));
    }

    @PostMapping
    @Operation(summary = "Créer une notification")
    public ResponseEntity<NotificationResponse> create(@Valid @RequestBody NotificationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(notificationService.create(request));
    }

    @PatchMapping("/{id}/read")
    @Operation(summary = "Marquer une notification comme lue")
    public ResponseEntity<NotificationResponse> markAsRead(@PathVariable Long id) {
        return ResponseEntity.ok(notificationService.markAsRead(id));
    }

    @PatchMapping("/read-all")
    @Operation(summary = "Marquer toutes les notifications d'un rôle comme lues")
    public ResponseEntity<List<NotificationResponse>> markAllAsRead(
            @RequestParam(required = false) String role) {
        return ResponseEntity.ok(notificationService.markAllAsRead(role));
    }
}
