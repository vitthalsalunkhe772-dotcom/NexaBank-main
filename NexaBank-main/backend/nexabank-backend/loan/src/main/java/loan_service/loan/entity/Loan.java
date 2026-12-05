package loan_service.loan.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "loans")
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long accountId;
    private Double principal;
    private Double interestRate;
    private Integer tenureMonths;
    private Double emiAmount;
    private Double remainingAmount;
    private String status;
    private LocalDateTime appliedAt;
    private LocalDateTime approvedAt;
}
