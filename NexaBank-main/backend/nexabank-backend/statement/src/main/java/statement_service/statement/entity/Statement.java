package statement_service.statement.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "statements")
public class Statement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long accountId;
    private String transactionType;  // CREDIT, DEBIT
    private String category;         // TRANSFER, LOAN_EMI, CARD_PAYMENT, DEPOSIT, WITHDRAWAL
    private Double amount;
    private Double balanceAfter;
    private String description;
    private String referenceId;
    private LocalDateTime transactionDate;
    private String status;           // SUCCESS, FAILED
}
