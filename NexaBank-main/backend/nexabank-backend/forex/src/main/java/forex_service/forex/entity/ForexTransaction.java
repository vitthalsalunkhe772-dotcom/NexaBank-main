package forex_service.forex.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="forex_transactions")
public class ForexTransaction {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long accountId;
    private String fromCurrency;
    private String toCurrency;
    private Double fromAmount;
    private Double toAmount;
    private Double rateApplied;
    private String transactionRef;
    private String status;
    private LocalDateTime executedAt;
}
