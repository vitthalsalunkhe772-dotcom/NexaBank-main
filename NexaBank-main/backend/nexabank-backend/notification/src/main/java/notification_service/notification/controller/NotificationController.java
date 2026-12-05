package notification_service.notification.controller;

import lombok.RequiredArgsConstructor;
import notification_service.notification.dto.NotificationRequest;
import notification_service.notification.entity.Notification;
import notification_service.notification.service.NotificationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping("/send")
    public Notification sendNotification(@RequestBody NotificationRequest request) {
        return notificationService.sendNotification(request);
    }

    @GetMapping("/user/{userId}")
    public List<Notification> getByUser(@PathVariable Long userId) {
        return notificationService.getNotificationsByUser(userId);
    }

    @GetMapping("/user/{userId}/unread")
    public List<Notification> getUnread(@PathVariable Long userId) {
        return notificationService.getUnreadByUser(userId);
    }

    @PutMapping("/{id}/read")
    public Notification markAsRead(@PathVariable Long id) {
        return notificationService.markAsRead(id);
    }

    @PutMapping("/user/{userId}/read-all")
    public String markAllAsRead(@PathVariable Long userId) {
        return notificationService.markAllAsRead(userId);
    }

    @GetMapping("/type/{type}")
    public List<Notification> getByType(@PathVariable String type) {
        return notificationService.getByType(type);
    }

    @GetMapping("/status/{status}")
    public List<Notification> getByStatus(@PathVariable String status) {
        return notificationService.getByStatus(status);
    }

    @GetMapping
    public List<Notification> getAll() {
        return notificationService.getAllNotifications();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return "Notification deleted";
    }
}
