package support_service.support.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "support_tickets")
public class SupportTicket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String ticketNumber;
    private String category;        // ACCOUNT, CARD, LOAN, PAYMENT, TRANSACTION, OTHER
    private String subject;
    private String description;
    private String priority;        // LOW, MEDIUM, HIGH, CRITICAL
    private String status;          // OPEN, IN_PROGRESS, RESOLVED, CLOSED

    private String assignedTo;      // agent name or ID
    private String resolutionNote;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime resolvedAt;
    private LocalDateTime closedAt;
}
