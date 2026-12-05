package beneficiary_service.beneficiary.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="beneficiaries")
public class Beneficiary {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String beneficiaryName;
    private String accountNumber;
    private String ifscCode;
    private String bankName;
    private String accountType;     // SAVINGS, CURRENT
    private String paymentType;     // NEFT, RTGS, IMPS, UPI
    private String upiId;
    private String nickname;
    private String status;          // PENDING, ACTIVE, BLOCKED, DELETED
    private LocalDateTime addedAt;
    private LocalDateTime activatedAt;
    private LocalDateTime updatedAt;
}
