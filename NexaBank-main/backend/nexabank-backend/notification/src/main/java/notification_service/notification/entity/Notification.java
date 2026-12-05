package notification_service.notification.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String type;       // TRANSACTION, LOAN, CARD, PAYMENT, GENERAL
    private String channel;    // EMAIL, SMS, PUSH
    private String title;
    private String message;
    private String status;     // SENT, FAILED, PENDING
    private Boolean isRead;
    private LocalDateTime createdAt;
    private LocalDateTime sentAt;
}
