package interest_service.interest.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class InterestRateRequest {
    private String productType;
    private String rateCategory;
    private Double annualRate;
    private Double minAmount;
    private Double maxAmount;
    private Integer minTenureMonths;
    private Integer maxTenureMonths;
    private String compoundingFrequency;
    private LocalDateTime effectiveFrom;
    private LocalDateTime effectiveTo;
}
