package forex_service.forex.dto;
import lombok.Data;

@Data
public class ForexTransactionRequest {
    private Long userId;
    private Long accountId;
    private String fromCurrency;
    private String toCurrency;
    private Double fromAmount;
}
