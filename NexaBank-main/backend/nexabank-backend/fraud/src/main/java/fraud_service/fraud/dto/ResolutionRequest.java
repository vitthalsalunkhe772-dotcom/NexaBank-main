package fraud_service.fraud.dto;
import lombok.Data;

@Data
public class ResolutionRequest {
    private String resolvedBy;
    private String resolutionNote;
    private String status;
}
