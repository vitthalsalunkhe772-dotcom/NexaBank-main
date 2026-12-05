package fraud_service.fraud.dto;
import lombok.Data;

@Data
public class FraudAlertRequest {
    private Long userId;
    private Long accountId;
    private Long transactionId;
    private String alertType;
    private String severity;
    private String description;
    private String ipAddress;
    private Double transactionAmount;
}
