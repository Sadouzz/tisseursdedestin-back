package com.maister.tisseursdedestin.features.notification.websocket;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.maister.tisseursdedestin.features.notification.dto.response.NotificationResponse;
import com.maister.tisseursdedestin.features.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationWebSocketHandler extends TextWebSocketHandler {

    private final NotificationRepository notificationRepository;
    private final Map<String, Set<WebSocketSession>> sessionsByRole = new ConcurrentHashMap<>();
    private final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        String role = extractRole(session);
        sessionsByRole.computeIfAbsent(role, k -> ConcurrentHashMap.newKeySet()).add(session);
        log.info("WebSocket notifications connecté pour le rôle {} (session={})", role, session.getId());

        List<NotificationResponse> initial = notificationRepository
                .findByRoleCibleOrderByDateCreationDesc(role)
                .stream()
                .map(NotificationResponse::from)
                .toList();

        sendJson(session, Map.of(
                "type", "INIT",
                "role", role,
                "notifications", initial
        ));
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        String role = extractRole(session);
        Set<WebSocketSession> set = sessionsByRole.get(role);
        if (set != null) {
            set.remove(session);
        }
        log.info("WebSocket notifications déconnecté (role={}, session={})", role, session.getId());
    }

    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) {
        String role = extractRole(session);
        Set<WebSocketSession> set = sessionsByRole.get(role);
        if (set != null) {
            set.remove(session);
        }
    }

    public void broadcastNewNotification(NotificationResponse notification) {
        String targetRole = notification.roleCible() != null
                ? notification.roleCible().trim().toUpperCase()
                : "ALL";
        Map<String, Object> payload = Map.of(
                "type", "NEW_NOTIFICATION",
                "notification", notification
        );

        if ("ALL".equals(targetRole)) {
            sessionsByRole.values().forEach(set -> set.forEach(s -> sendJson(s, payload)));
        } else {
            Set<WebSocketSession> targets = sessionsByRole.get(targetRole);
            if (targets != null) {
                targets.forEach(s -> sendJson(s, payload));
            }
        }
    }

    public void broadcastSync(String role, List<NotificationResponse> notifications) {
        String normalized = role != null ? role.trim().toUpperCase() : "ALL";
        Map<String, Object> payload = Map.of(
                "type", "SYNC",
                "role", normalized,
                "notifications", notifications
        );

        if ("ALL".equals(normalized)) {
            sessionsByRole.values().forEach(set -> set.forEach(s -> sendJson(s, payload)));
        } else {
            Set<WebSocketSession> targets = sessionsByRole.get(normalized);
            if (targets != null) {
                targets.forEach(s -> sendJson(s, payload));
            }
        }
    }

    private void sendJson(WebSocketSession session, Object payload) {
        if (!session.isOpen()) return;
        try {
            String json = objectMapper.writeValueAsString(payload);
            synchronized (session) {
                if (session.isOpen()) {
                    session.sendMessage(new TextMessage(json));
                }
            }
        } catch (IOException e) {
            log.warn("Erreur d'envoi WebSocket (session={}): {}", session.getId(), e.getMessage());
        }
    }

    private String extractRole(WebSocketSession session) {
        URI uri = session.getUri();
        if (uri != null && uri.getQuery() != null) {
            for (String param : uri.getQuery().split("&")) {
                String[] kv = param.split("=");
                if (kv.length == 2 && "role".equalsIgnoreCase(kv[0]) && !kv[1].isBlank()) {
                    return kv[1].trim().toUpperCase();
                }
            }
        }
        return "FONDATION";
    }
}
