package com.maister.tisseursdedestin.features.user.controller;

import com.maister.tisseursdedestin.features.user.data.entity.User;
import com.maister.tisseursdedestin.features.user.data.enums.Role;
import com.maister.tisseursdedestin.features.user.data.enums.StatutValidation;
import com.maister.tisseursdedestin.features.user.dto.request.ChangePasswordRequest;
import com.maister.tisseursdedestin.features.user.dto.request.UserUpdateRequest;
import com.maister.tisseursdedestin.features.user.dto.response.UserListResponse;
import com.maister.tisseursdedestin.features.user.service.UserService;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@Tag(name = "Gestion des utilisateurs", description = "API pour la gestion des utilisateurs")
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    @Operation(summary = "Récupérer le profil de l'utilisateur connecté")
    public ResponseEntity<UserListResponse> getCurrentUser() {
        return ResponseEntity.ok(UserListResponse.from(userService.getCurrentUser()));
    }

    @PutMapping("/me")
    @Operation(summary = "Mettre à jour le profil de l'utilisateur connecté")
    public ResponseEntity<UserListResponse> updateCurrentUser(@RequestBody @Valid UserUpdateRequest request) {
        return ResponseEntity.ok(UserListResponse.from(userService.updateCurrentUser(request)));
    }

    @PostMapping("/me/change-password")
    @Operation(summary = "Changer le mot de passe de l'utilisateur connecté")
    public ResponseEntity<Map<String, String>> changeMyPassword(@RequestBody @Valid ChangePasswordRequest request) {
        userService.changePasswordForCurrentUser(request.oldPassword(), request.newPassword());
        return ResponseEntity.ok(Map.of("message", "Mot de passe modifié avec succès !"));
    }

    @GetMapping
    @Operation(summary = "Lister tous les utilisateurs ou rechercher par mot-clé avec pagination")
    public ResponseEntity<Page<UserListResponse>> getUsers(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return ResponseEntity
                    .ok(userService.searchUsers(keyword.trim(), page, size).map(UserListResponse::from));
        }
        return ResponseEntity.ok(userService.getAllUsers(page, size).map(UserListResponse::from));
    }

    @GetMapping("/all")
    @Operation(summary = "Lister tous les utilisateurs sans pagination")
    public ResponseEntity<List<UserListResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers().stream().map(UserListResponse::from).toList());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Récupérer un utilisateur par son ID")
    public ResponseEntity<UserListResponse> getUserById(@PathVariable Long id) {
        User user = userService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Utilisateur non trouvé avec l'id : " + id));
        return ResponseEntity.ok(UserListResponse.from(user));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Mettre à jour un utilisateur")
    public ResponseEntity<UserListResponse> updateUser(
            @PathVariable Long id,
            @RequestBody @Valid UserUpdateRequest request) {
        User updated = userService.updateUser(id, request);
        return ResponseEntity.ok(UserListResponse.from(updated));
    }

    @PatchMapping("/{id}/archive")
    @Operation(summary = "Archiver un utilisateur")
    public ResponseEntity<Map<String, String>> archiveUser(@PathVariable Long id) {
        userService.archiveUser(id);
        return ResponseEntity.ok(Map.of("message", "Utilisateur archivé avec succès !"));
    }

    @PatchMapping("/{id}/unarchive")
    @Operation(summary = "Désarchiver un utilisateur")
    public ResponseEntity<Map<String, String>> unarchiveUser(@PathVariable Long id) {
        userService.unarchiveUser(id);
        return ResponseEntity.ok(Map.of("message", "Utilisateur désarchivé avec succès !"));
    }

    @PatchMapping("/{id}/toggle-status")
    @Operation(summary = "Basculer l'état actif/inactif d'un utilisateur")
    public ResponseEntity<UserListResponse> toggleUserStatus(@PathVariable Long id) {
        User user = userService.toggleUserStatus(id);
        return ResponseEntity.ok(UserListResponse.from(user));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un utilisateur")
    public ResponseEntity<Map<String, String>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(Map.of("message", "Utilisateur supprimé avec succès !"));
    }

    @PatchMapping("/{id}/valider")
    @Operation(summary = "Valider un compte utilisateur")
    public ResponseEntity<UserListResponse> validateUser(@PathVariable Long id) {
        return ResponseEntity.ok(UserListResponse.from(userService.updateValidationStatus(id, StatutValidation.VALIDE)));
    }

    @PatchMapping("/{id}/refuser")
    @Operation(summary = "Refuser un compte utilisateur")
    public ResponseEntity<UserListResponse> rejectUser(@PathVariable Long id) {
        return ResponseEntity.ok(UserListResponse.from(userService.updateValidationStatus(id, StatutValidation.REFUSE)));
    }

    @GetMapping("/roles")
    @Operation(summary = "Lister les rôles disponibles")
    public ResponseEntity<List<String>> getRoles() {
        return ResponseEntity.ok(Arrays.stream(Role.values()).map(Enum::name).toList());
    }
}
