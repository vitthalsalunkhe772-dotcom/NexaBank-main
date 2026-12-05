package interest_service.interest.dto;

import lombok.Data;

@Data
public class InterestCalculationResponse {
    private Double principal;
    private Double annualRate;
    private Integer tenureMonths;
    private String compoundingFrequency;
    private Double totalInterest;
    private Double maturityAmount;
    private Double monthlyEmi;          // applicable for loans
}
