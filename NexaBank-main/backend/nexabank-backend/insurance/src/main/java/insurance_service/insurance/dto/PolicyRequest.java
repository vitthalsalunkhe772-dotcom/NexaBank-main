package insurance_service.insurance.dto;
import lombok.Data;
import java.time.LocalDate;

@Data
public class PolicyRequest {
    private Long userId;
    private Long accountId;
    private String insuranceType;
    private String planName;
    private Double sumAssured;
    private Double premiumAmount;
    private String premiumFrequency;
    private LocalDate startDate;
    private LocalDate endDate;
    private String nomineeName;
    private String nomineeRelation;
}
