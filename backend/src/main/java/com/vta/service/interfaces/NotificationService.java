package com.vta.service.interfaces;

import com.vta.dto.response.NotificationResponse;
import com.vta.dto.response.PagedResponse;
import com.vta.enums.NotificationType;
import com.vta.entity.User;

public interface NotificationService {
    PagedResponse<NotificationResponse> getUserNotifications(Long userId, int page, int size);
    long getUnreadCount(Long userId);
    void markAsRead(Long notificationId, Long userId);
    void markAllAsRead(Long userId);
    void sendNotification(User user, NotificationType type, String title, String message);
    void sendNotificationToAll(NotificationType type, String title, String message);
}
