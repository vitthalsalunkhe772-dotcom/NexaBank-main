package deposit_service.deposit.dto;
import lombok.Data;

@Data
public class DepositRequest {
    private Long userId;
    private Long accountId;
    private Double principalAmount;
    private Double interestRate;
    private Integer tenureMonths;
    private String compoundingFrequency;
    private boolean autoRenew;
}
