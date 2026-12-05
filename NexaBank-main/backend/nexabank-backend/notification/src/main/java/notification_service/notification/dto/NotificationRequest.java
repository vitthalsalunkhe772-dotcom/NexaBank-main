package notification_service.notification.dto;

import lombok.Data;

@Data
public class NotificationRequest {
    private Long userId;
    private String type;
    private String channel;
    private String title;
    private String message;
}
