package interest_service.interest.dto;

import lombok.Data;

@Data
public class InterestCalculationRequest {
    private String productType;
    private Double principal;
    private Integer tenureMonths;
    private Double annualRate;          // optional: if not provided, fetched from active rates
    private String compoundingFrequency; // optional
}
