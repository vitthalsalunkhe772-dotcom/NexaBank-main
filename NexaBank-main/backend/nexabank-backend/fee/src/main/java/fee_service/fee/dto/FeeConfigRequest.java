package fee_service.fee.dto;
import lombok.Data;

@Data
public class FeeConfigRequest {
    private String feeType;
    private String applicableTo;
    private Double feeAmount;
    private Double feePercentage;
    private boolean isPercentage;
    private Double minFee;
    private Double maxFee;
}
