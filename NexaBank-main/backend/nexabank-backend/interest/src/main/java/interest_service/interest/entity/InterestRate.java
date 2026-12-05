package interest_service.interest.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "interest_rates")
public class InterestRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productType;         // SAVINGS, LOAN, FIXED_DEPOSIT, RECURRING_DEPOSIT, CREDIT_CARD
    private String rateCategory;        // STANDARD, SENIOR_CITIZEN, SPECIAL, PROMOTIONAL
    private Double annualRate;          // e.g. 8.5 means 8.5%
    private Double minAmount;
    private Double maxAmount;
    private Integer minTenureMonths;
    private Integer maxTenureMonths;
    private String compoundingFrequency; // MONTHLY, QUARTERLY, HALF_YEARLY, ANNUALLY
    private String status;              // ACTIVE, INACTIVE
    private LocalDateTime effectiveFrom;
    private LocalDateTime effectiveTo;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
