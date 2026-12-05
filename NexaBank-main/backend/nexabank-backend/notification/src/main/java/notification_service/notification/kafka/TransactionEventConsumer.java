package notification_service.notification.kafka;

import notification_service.notification.entity.Notification;
import notification_service.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class TransactionEventConsumer {

    private final NotificationRepository notificationRepository;

    @KafkaListener(topics = "transaction-events", groupId = "notification-group")
    public void handleTransactionEvent(String message) {
        Notification notification = new Notification();
        notification.setType("TRANSACTION");
        notification.setMessage("Transaction event received: " + message);
        notification.setStatus("SENT");
        notification.setCreatedAt(LocalDateTime.now());
        notificationRepository.save(notification);
        System.out.println("[NOTIFICATION] Transaction event consumed: " + message);
    }

    @KafkaListener(topics = "payment-events", groupId = "notification-group")
    public void handlePaymentEvent(String message) {
        Notification notification = new Notification();
        notification.setType("PAYMENT");
        notification.setMessage("Payment event received: " + message);
        notification.setStatus("SENT");
        notification.setCreatedAt(LocalDateTime.now());
        notificationRepository.save(notification);
        System.out.println("[NOTIFICATION] Payment event consumed: " + message);
    }
}
