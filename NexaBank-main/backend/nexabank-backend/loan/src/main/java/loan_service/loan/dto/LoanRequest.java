package loan_service.loan.dto;

import lombok.Data;

@Data
public class LoanRequest {
    private Long userId;
    private Long accountId;
    private Double principal;
    private Double interestRate;
    private Integer tenureMonths;
}
