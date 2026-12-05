package upi_service.upi.dto;
import lombok.Data;

@Data
public class VpaRequest {
    private Long userId;
    private Long accountId;
    private String vpa;
    private boolean isPrimary;
}
