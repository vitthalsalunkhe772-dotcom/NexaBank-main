package fee_service.fee.dto;
import lombok.Data;

@Data
public class FeeChargeRequest {
    private Long userId;
    private Long accountId;
    private Long feeConfigId;
    private String feeType;
    private Double baseAmount;
}
