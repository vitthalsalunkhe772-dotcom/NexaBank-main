package audit_service.audit.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String serviceName;         // AUTH, ACCOUNT, CARD, LOAN, TRANSACTION, etc.
    private String action;              // CREATE, UPDATE, DELETE, LOGIN, LOGOUT, etc.
    private String entityType;          // User, Account, Card, Loan, Transaction
    private Long entityId;
    private String ipAddress;
    private String httpMethod;          // GET, POST, PUT, DELETE
    private String endpoint;
    private String requestPayload;
    private String responseStatus;      // SUCCESS, FAILURE
    private String failureReason;
    private LocalDateTime performedAt;
}
