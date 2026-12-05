package interest_service.interest.service;

import interest_service.interest.dto.InterestCalculationRequest;
import interest_service.interest.dto.InterestCalculationResponse;
import interest_service.interest.dto.InterestRateRequest;
import interest_service.interest.entity.InterestRate;
import interest_service.interest.repository.InterestRateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InterestService {

    private final InterestRateRepository interestRateRepository;

    public InterestRate createRate(InterestRateRequest request) {
        InterestRate rate = new InterestRate();
        rate.setProductType(request.getProductType().toUpperCase());
        rate.setRateCategory(request.getRateCategory().toUpperCase());
        rate.setAnnualRate(request.getAnnualRate());
        rate.setMinAmount(request.getMinAmount());
        rate.setMaxAmount(request.getMaxAmount());
        rate.setMinTenureMonths(request.getMinTenureMonths());
        rate.setMaxTenureMonths(request.getMaxTenureMonths());
        rate.setCompoundingFrequency(request.getCompoundingFrequency() != null
                ? request.getCompoundingFrequency().toUpperCase() : "MONTHLY");
        rate.setStatus("ACTIVE");
        rate.setEffectiveFrom(request.getEffectiveFrom() != null ? request.getEffectiveFrom() : LocalDateTime.now());
        rate.setEffectiveTo(request.getEffectiveTo());
        rate.setCreatedAt(LocalDateTime.now());
        return interestRateRepository.save(rate);
    }

    public InterestRate updateRate(Long id, InterestRateRequest request) {
        InterestRate rate = getById(id);
        rate.setAnnualRate(request.getAnnualRate());
        rate.setMinAmount(request.getMinAmount());
        rate.setMaxAmount(request.getMaxAmount());
        rate.setMinTenureMonths(request.getMinTenureMonths());
        rate.setMaxTenureMonths(request.getMaxTenureMonths());
        if (request.getCompoundingFrequency() != null)
            rate.setCompoundingFrequency(request.getCompoundingFrequency().toUpperCase());
        rate.setEffectiveTo(request.getEffectiveTo());
        rate.setUpdatedAt(LocalDateTime.now());
        return interestRateRepository.save(rate);
    }

    public InterestRate deactivateRate(Long id) {
        InterestRate rate = getById(id);
        if (rate.getStatus().equals("INACTIVE")) throw new RuntimeException("Rate is already inactive");
        rate.setStatus("INACTIVE");
        rate.setUpdatedAt(LocalDateTime.now());
        return interestRateRepository.save(rate);
    }

    public InterestRate activateRate(Long id) {
        InterestRate rate = getById(id);
        if (rate.getStatus().equals("ACTIVE")) throw new RuntimeException("Rate is already active");
        rate.setStatus("ACTIVE");
        rate.setUpdatedAt(LocalDateTime.now());
        return interestRateRepository.save(rate);
    }

    public InterestRate getById(Long id) {
        return interestRateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Interest rate not found with id: " + id));
    }

    public List<InterestRate> getByProductType(String productType) {
        return interestRateRepository.findByProductType(productType.toUpperCase());
    }

    public List<InterestRate> getActiveByProductType(String productType) {
        return interestRateRepository.findByProductTypeAndStatus(productType.toUpperCase(), "ACTIVE");
    }

    public List<InterestRate> getByStatus(String status) {
        return interestRateRepository.findByStatus(status.toUpperCase());
    }

    public List<InterestRate> getByCategory(String category) {
        return interestRateRepository.findByRateCategory(category.toUpperCase());
    }

    public List<InterestRate> getAllRates() {
        return interestRateRepository.findAll();
    }

    public InterestCalculationResponse calculate(InterestCalculationRequest request) {
        double principal = request.getPrincipal();
        int tenureMonths = request.getTenureMonths();
        double annualRate = request.getAnnualRate();
        String frequency = request.getCompoundingFrequency() != null
                ? request.getCompoundingFrequency().toUpperCase() : "MONTHLY";

        // If annualRate not provided, fetch from active rates
        if (annualRate <= 0 && request.getProductType() != null) {
            List<InterestRate> active = interestRateRepository
                    .findByProductTypeAndStatus(request.getProductType().toUpperCase(), "ACTIVE");
            if (!active.isEmpty()) {
                annualRate = active.get(0).getAnnualRate();
                frequency = active.get(0).getCompoundingFrequency();
            }
        }

        int n = getCompoundingPerYear(frequency);
        double ratePerPeriod = annualRate / 100.0 / n;
        double totalPeriods = (double) tenureMonths / 12.0 * n;

        double maturityAmount = principal * Math.pow(1 + ratePerPeriod, totalPeriods);
        double totalInterest = maturityAmount - principal;

        // EMI calculation (for loans)
        double monthlyRate = annualRate / 100.0 / 12;
        double emi = (principal * monthlyRate * Math.pow(1 + monthlyRate, tenureMonths))
                / (Math.pow(1 + monthlyRate, tenureMonths) - 1);

        InterestCalculationResponse response = new InterestCalculationResponse();
        response.setPrincipal(principal);
        response.setAnnualRate(annualRate);
        response.setTenureMonths(tenureMonths);
        response.setCompoundingFrequency(frequency);
        response.setTotalInterest(Math.round(totalInterest * 100.0) / 100.0);
        response.setMaturityAmount(Math.round(maturityAmount * 100.0) / 100.0);
        response.setMonthlyEmi(Math.round(emi * 100.0) / 100.0);
        return response;
    }

    private int getCompoundingPerYear(String frequency) {
        return switch (frequency) {
            case "QUARTERLY" -> 4;
            case "HALF_YEARLY" -> 2;
            case "ANNUALLY" -> 1;
            default -> 12; // MONTHLY
        };
    }
}
