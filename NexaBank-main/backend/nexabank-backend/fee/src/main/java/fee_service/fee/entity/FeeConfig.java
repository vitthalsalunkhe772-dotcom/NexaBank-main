package fee_service.fee.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="fee_configs")
public class FeeConfig {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String feeType;         // TRANSACTION, LOAN_PROCESSING, CARD_ISSUANCE, ATM_WITHDRAWAL, LATE_PAYMENT, ACCOUNT_MAINTENANCE
    private String applicableTo;    // SAVINGS, CURRENT, LOAN, CARD, ALL
    private Double feeAmount;
    private Double feePercentage;   // if percentage-based
    private boolean isPercentage;
    private Double minFee;
    private Double maxFee;
    private String status;          // ACTIVE, INACTIVE
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
