package deposit_service.deposit.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Data @Table(name="fixed_deposits")
public class FixedDeposit {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long accountId;
    private String fdNumber;
    private Double principalAmount;
    private Double interestRate;
    private Integer tenureMonths;
    private String compoundingFrequency; // MONTHLY, QUARTERLY, ANNUALLY
    private Double maturityAmount;
    private String status;           // ACTIVE, MATURED, PREMATURELY_CLOSED, RENEWED
    private boolean autoRenew;
    private LocalDate startDate;
    private LocalDate maturityDate;
    private Double penaltyOnPrematureWithdrawal;
    private LocalDateTime createdAt;
    private LocalDateTime closedAt;
}
