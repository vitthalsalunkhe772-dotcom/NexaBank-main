package forex_service.forex.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="exchange_rates")
public class ExchangeRate {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String fromCurrency;
    private String toCurrency;
    private Double rate;
    private Double buyRate;
    private Double sellRate;
    private LocalDateTime effectiveAt;
    private LocalDateTime updatedAt;
}
