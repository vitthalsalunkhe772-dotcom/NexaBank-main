package payment_service.payment.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long fromAccountId;
    private Long toAccountId;
    private Double amount;
    private String paymentMode;     // UPI, NETBANKING, CARD, WALLET
    private String paymentType;     // SEND, RECEIVE, BILL, RECHARGE, EMI
    private String upiId;
    private String description;
    private String referenceNumber;
    private String status;          // PENDING, SUCCESS, FAILED, REFUNDED
    private String failureReason;
    private LocalDateTime initiatedAt;
    private LocalDateTime completedAt;
}
