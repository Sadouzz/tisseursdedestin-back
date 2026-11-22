package com.maister.tisseursdedestin.features.notification.service;

import com.maister.tisseursdedestin.features.notification.dto.request.NotificationRequest;
import com.maister.tisseursdedestin.features.notification.dto.response.NotificationResponse;

import java.util.List;

public interface NotificationService {
    List<NotificationResponse> getByRole(String role);
    NotificationResponse create(NotificationRequest request);
    NotificationResponse markAsRead(Long id);
    List<NotificationResponse> markAllAsRead(String role);
}
