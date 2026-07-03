package com.vta.service.impl;

import com.vta.dto.response.NotificationResponse;
import com.vta.dto.response.PagedResponse;
import com.vta.entity.Notification;
import com.vta.entity.User;
import com.vta.enums.NotificationType;
import com.vta.mapper.NotificationMapper;
import com.vta.repository.NotificationRepository;
import com.vta.service.interfaces.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    @Override
    public PagedResponse<NotificationResponse> getUserNotifications(Long userId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("sentAt").descending());
        Page<Notification> notifications = notificationRepository.findByUserIdOrderBySentAtDesc(userId, pageable);
        List<NotificationResponse> content = notifications.getContent().stream()
            .map(notificationMapper::toResponse).collect(Collectors.toList());
        return PagedResponse.<NotificationResponse>builder()
            .content(content).page(notifications.getNumber()).size(notifications.getSize())
            .totalElements(notifications.getTotalElements()).totalPages(notifications.getTotalPages())
            .first(notifications.isFirst()).last(notifications.isLast()).empty(notifications.isEmpty()).build();
    }

    @Override
    public long getUnreadCount(Long userId) {
        return notificationRepository.countByUserIdAndIsReadFalse(userId);
    }

    @Override
    @Transactional
    public void markAsRead(Long notificationId, Long userId) {
        notificationRepository.findById(notificationId).ifPresent(n -> {
            if (n.getUser().getId().equals(userId)) {
                n.setIsRead(true);
                n.setReadAt(LocalDateTime.now());
                notificationRepository.save(n);
            }
        });
    }

    @Override
    @Transactional
    public void markAllAsRead(Long userId) {
        notificationRepository.markAllAsRead(userId);
    }

    @Override
    @Transactional
    public void sendNotification(User user, NotificationType type, String title, String message) {
        Notification notification = Notification.builder()
            .user(user).type(type).title(title).message(message)
            .sentAt(LocalDateTime.now()).isRead(false).build();
        notificationRepository.save(notification);
    }

    @Override
    @Transactional
    public void sendNotificationToAll(NotificationType type, String title, String message) {
        // Would need UserRepository to iterate all users
    }
}
