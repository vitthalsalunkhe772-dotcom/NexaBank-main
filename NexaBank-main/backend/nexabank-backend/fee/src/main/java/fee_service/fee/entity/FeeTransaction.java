package fee_service.fee.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="fee_transactions")
public class FeeTransaction {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long accountId;
    private Long feeConfigId;
    private String feeType;
    private Double baseAmount;
    private Double feeCharged;
    private String status;          // CHARGED, WAIVED, REVERSED
    private String waiverReason;
    private LocalDateTime chargedAt;
}
