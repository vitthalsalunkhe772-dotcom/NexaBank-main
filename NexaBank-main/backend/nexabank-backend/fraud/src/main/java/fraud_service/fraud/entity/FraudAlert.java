package fraud_service.fraud.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="fraud_alerts")
public class FraudAlert {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long accountId;
    private Long transactionId;
    private String alertType;       // VELOCITY, LARGE_AMOUNT, UNUSUAL_LOCATION, MULTIPLE_FAILURES, BLACKLISTED_IP
    private String severity;        // LOW, MEDIUM, HIGH, CRITICAL
    private String description;
    private String status;          // OPEN, REVIEWED, RESOLVED, FALSE_POSITIVE
    private String ipAddress;
    private Double transactionAmount;
    private String resolvedBy;
    private String resolutionNote;
    private LocalDateTime detectedAt;
    private LocalDateTime resolvedAt;
}
