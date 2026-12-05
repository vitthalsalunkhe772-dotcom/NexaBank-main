package insurance_service.insurance.dto;
import lombok.Data;

@Data
public class ClaimRequest {
    private Long policyId;
    private Long userId;
    private String claimType;
    private Double claimAmount;
    private String description;
}
