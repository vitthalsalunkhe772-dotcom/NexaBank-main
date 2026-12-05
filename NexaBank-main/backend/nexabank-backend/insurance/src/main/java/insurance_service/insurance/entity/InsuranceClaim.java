package insurance_service.insurance.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="insurance_claims")
public class InsuranceClaim {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long policyId;
    private Long userId;
    private String claimNumber;
    private String claimType;
    private Double claimAmount;
    private Double approvedAmount;
    private String description;
    private String status;          // SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED, PAID
    private String rejectionReason;
    private LocalDateTime submittedAt;
    private LocalDateTime resolvedAt;
}
