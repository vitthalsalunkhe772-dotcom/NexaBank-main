package notification_service.notification.service;

import lombok.RequiredArgsConstructor;
import notification_service.notification.dto.NotificationRequest;
import notification_service.notification.entity.Notification;
import notification_service.notification.repository.NotificationRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Notification sendNotification(NotificationRequest request) {
        Notification notification = new Notification();
        notification.setUserId(request.getUserId());
        notification.setType(request.getType());
        notification.setChannel(request.getChannel());
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setIsRead(false);
        notification.setCreatedAt(LocalDateTime.now());

        try {
            // Simulate sending notification (EMAIL/SMS/PUSH)
            simulateSend(request.getChannel(), request.getTitle(), request.getMessage());
            notification.setStatus("SENT");
            notification.setSentAt(LocalDateTime.now());
        } catch (Exception e) {
            notification.setStatus("FAILED");
        }

        return notificationRepository.save(notification);
    }

    public List<Notification> getNotificationsByUser(Long userId) {
        return notificationRepository.findByUserId(userId);
    }

    public List<Notification> getUnreadByUser(Long userId) {
        return notificationRepository.findByUserIdAndIsRead(userId, false);
    }

    public Notification markAsRead(Long notificationId) {
        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));
        notification.setIsRead(true);
        return notificationRepository.save(notification);
    }

    public String markAllAsRead(Long userId) {
        List<Notification> unread = notificationRepository.findByUserIdAndIsRead(userId, false);
        unread.forEach(n -> n.setIsRead(true));
        notificationRepository.saveAll(unread);
        return "All notifications marked as read for user " + userId;
    }

    public List<Notification> getByType(String type) {
        return notificationRepository.findByType(type);
    }

    public List<Notification> getByStatus(String status) {
        return notificationRepository.findByStatus(status);
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public void deleteNotification(Long notificationId) {
        notificationRepository.deleteById(notificationId);
    }

    private void simulateSend(String channel, String title, String message) {
        switch (channel.toUpperCase()) {
            case "EMAIL" -> System.out.println("[EMAIL] " + title + ": " + message);
            case "SMS"   -> System.out.println("[SMS] " + title + ": " + message);
            case "PUSH"  -> System.out.println("[PUSH] " + title + ": " + message);
            default      -> System.out.println("[NOTIFICATION] " + title + ": " + message);
        }
    }
}
