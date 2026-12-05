package limit_service.limit.dto;
import lombok.Data;

@Data
public class LimitRequest {
    private Long userId;
    private String limitType;
    private Double maxAmount;
    private String resetCycle;
}
