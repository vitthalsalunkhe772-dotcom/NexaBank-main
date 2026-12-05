package limit_service.limit.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="transaction_limits")
public class TransactionLimit {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String limitType;       // DAILY_TRANSFER, PER_TRANSACTION, ATM_WITHDRAWAL, UPI, NEFT, RTGS, IMPS
    private Double maxAmount;
    private Double usedAmount;
    private Double remainingAmount;
    private String resetCycle;      // DAILY, MONTHLY
    private LocalDateTime lastResetAt;
    private LocalDateTime updatedAt;
}
