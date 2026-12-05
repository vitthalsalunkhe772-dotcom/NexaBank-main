package upi_service.upi.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="upi_transactions")
public class UpiTransaction {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String senderVpa;
    private String receiverVpa;
    private Double amount;
    private String paymentMode;     // UPI, NEFT, RTGS, IMPS
    private String transactionRef;  // UTR number
    private String remarks;
    private String status;          // INITIATED, PENDING, SUCCESS, FAILED, REVERSED
    private String failureReason;
    private LocalDateTime initiatedAt;
    private LocalDateTime completedAt;
}
