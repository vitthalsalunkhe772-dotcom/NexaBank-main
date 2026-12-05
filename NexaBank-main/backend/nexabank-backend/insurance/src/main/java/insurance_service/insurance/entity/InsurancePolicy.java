package insurance_service.insurance.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Data @Table(name="insurance_policies")
public class InsurancePolicy {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long accountId;
    private String policyNumber;
    private String insuranceType;   // LIFE, HEALTH, VEHICLE, HOME, TRAVEL
    private String planName;
    private Double sumAssured;
    private Double premiumAmount;
    private String premiumFrequency; // MONTHLY, QUARTERLY, ANNUALLY
    private String status;           // ACTIVE, LAPSED, CLAIMED, CANCELLED, EXPIRED
    private LocalDate startDate;
    private LocalDate endDate;
    private LocalDate nextPremiumDue;
    private String nomineeNname;
    private String nomineeRelation;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
