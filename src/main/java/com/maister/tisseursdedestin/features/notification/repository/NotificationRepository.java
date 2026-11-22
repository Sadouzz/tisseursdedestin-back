package com.maister.tisseursdedestin.features.notification.repository;

import com.maister.tisseursdedestin.features.notification.data.entity.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByRoleCibleOrderByDateCreationDesc(String roleCible);
    List<Notification> findAllByOrderByDateCreationDesc();
}
