package com.vta.websocket;

import com.vta.dto.response.AlertResponse;
import com.vta.dto.response.VehicleDetectionResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class WebSocketHandler {

    private final SimpMessagingTemplate messagingTemplate;

    public void sendDetectionUpdate(VehicleDetectionResponse detection) {
        messagingTemplate.convertAndSend("/topic/detections", detection);
    }

    public void sendAlert(AlertResponse alert) {
        messagingTemplate.convertAndSend("/topic/alerts", alert);
    }

    public void sendNotification(Long userId, Object notification) {
        messagingTemplate.convertAndSendToUser(
            userId.toString(), "/queue/notifications", notification);
    }

    public void sendSystemStatus(Object status) {
        messagingTemplate.convertAndSend("/topic/system-status", status);
    }

    public void sendDashboardUpdate(Object data) {
        messagingTemplate.convertAndSend("/topic/dashboard", data);
    }
}
