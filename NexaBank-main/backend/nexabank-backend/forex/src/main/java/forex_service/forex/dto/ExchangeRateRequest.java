package forex_service.forex.dto;
import lombok.Data;

@Data
public class ExchangeRateRequest {
    private String fromCurrency;
    private String toCurrency;
    private Double rate;
    private Double buyRate;
    private Double sellRate;
}
