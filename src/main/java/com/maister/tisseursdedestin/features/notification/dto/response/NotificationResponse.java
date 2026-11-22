package com.maister.tisseursdedestin.features.notification.dto.response;

import com.maister.tisseursdedestin.features.notification.data.entity.Notification;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record NotificationResponse(
        Long id,
        String roleCible,
        String titre,
        String message,
        String categorie,
        String lien,
        boolean lu,
        LocalDateTime dateCreation
) {
    public static NotificationResponse from(Notification n) {
        return NotificationResponse.builder()
                .id(n.getId())
                .roleCible(n.getRoleCible())
                .titre(n.getTitre())
                .message(n.getMessage())
                .categorie(n.getCategorie())
                .lien(n.getLien())
                .lu(n.isLu())
                .dateCreation(n.getDateCreation())
                .build();
    }
}
