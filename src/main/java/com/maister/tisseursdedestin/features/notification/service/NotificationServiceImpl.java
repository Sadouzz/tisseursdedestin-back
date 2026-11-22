package com.maister.tisseursdedestin.features.notification.service;

import com.maister.tisseursdedestin.features.notification.data.entity.Notification;
import com.maister.tisseursdedestin.features.notification.dto.request.NotificationRequest;
import com.maister.tisseursdedestin.features.notification.dto.response.NotificationResponse;
import com.maister.tisseursdedestin.features.notification.repository.NotificationRepository;
import com.maister.tisseursdedestin.features.notification.websocket.NotificationWebSocketHandler;
import com.maister.tisseursdedestin.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationWebSocketHandler webSocketHandler;

    @Override
    public List<NotificationResponse> getByRole(String role) {
        List<Notification> list = (role != null && !role.isBlank())
                ? notificationRepository.findByRoleCibleOrderByDateCreationDesc(role.trim().toUpperCase())
                : notificationRepository.findAllByOrderByDateCreationDesc();
        return list.stream().map(NotificationResponse::from).toList();
    }

    @Override
    @Transactional
    public NotificationResponse create(NotificationRequest request) {
        Notification notification = Notification.builder()
                .roleCible(request.roleCible().trim().toUpperCase())
                .titre(request.titre().trim())
                .message(request.message())
                .categorie(request.categorie() != null ? request.categorie().trim().toUpperCase() : "INFO")
                .lien(request.lien() != null ? request.lien().trim() : "/app")
                .lu(false)
                .dateCreation(LocalDateTime.now())
                .build();
        NotificationResponse saved = NotificationResponse.from(notificationRepository.save(notification));
        webSocketHandler.broadcastNewNotification(saved);
        return saved;
    }

    @Override
    @Transactional
    public NotificationResponse markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Notification non trouvée : " + id));
        notification.setLu(true);
        NotificationResponse saved = NotificationResponse.from(notificationRepository.save(notification));
        List<NotificationResponse> updatedList = getByRole(notification.getRoleCible());
        webSocketHandler.broadcastSync(notification.getRoleCible(), updatedList);
        return saved;
    }

    @Override
    @Transactional
    public List<NotificationResponse> markAllAsRead(String role) {
        List<Notification> list = (role != null && !role.isBlank())
                ? notificationRepository.findByRoleCibleOrderByDateCreationDesc(role.trim().toUpperCase())
                : notificationRepository.findAllByOrderByDateCreationDesc();
        for (Notification n : list) {
            n.setLu(true);
        }
        List<NotificationResponse> saved = notificationRepository.saveAll(list).stream()
                .map(NotificationResponse::from)
                .toList();
        webSocketHandler.broadcastSync(role, saved);
        return saved;
    }
}
