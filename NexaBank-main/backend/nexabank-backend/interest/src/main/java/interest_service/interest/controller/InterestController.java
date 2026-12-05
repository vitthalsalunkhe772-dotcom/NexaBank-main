package interest_service.interest.controller;

import interest_service.interest.dto.InterestCalculationRequest;
import interest_service.interest.dto.InterestCalculationResponse;
import interest_service.interest.dto.InterestRateRequest;
import interest_service.interest.entity.InterestRate;
import interest_service.interest.service.InterestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/interest")
@RequiredArgsConstructor
public class InterestController {

    private final InterestService interestService;

    @PostMapping("/rates")
    public InterestRate createRate(@RequestBody InterestRateRequest request) {
        return interestService.createRate(request);
    }

    @PutMapping("/rates/{id}")
    public InterestRate updateRate(@PathVariable Long id, @RequestBody InterestRateRequest request) {
        return interestService.updateRate(id, request);
    }

    @PutMapping("/rates/{id}/deactivate")
    public InterestRate deactivateRate(@PathVariable Long id) {
        return interestService.deactivateRate(id);
    }

    @PutMapping("/rates/{id}/activate")
    public InterestRate activateRate(@PathVariable Long id) {
        return interestService.activateRate(id);
    }

    @GetMapping("/rates/{id}")
    public InterestRate getById(@PathVariable Long id) {
        return interestService.getById(id);
    }

    @GetMapping("/rates/product/{productType}")
    public List<InterestRate> getByProductType(@PathVariable String productType) {
        return interestService.getByProductType(productType);
    }

    @GetMapping("/rates/product/{productType}/active")
    public List<InterestRate> getActiveByProductType(@PathVariable String productType) {
        return interestService.getActiveByProductType(productType);
    }

    @GetMapping("/rates/status/{status}")
    public List<InterestRate> getByStatus(@PathVariable String status) {
        return interestService.getByStatus(status);
    }

    @GetMapping("/rates/category/{category}")
    public List<InterestRate> getByCategory(@PathVariable String category) {
        return interestService.getByCategory(category);
    }

    @GetMapping("/rates")
    public List<InterestRate> getAllRates() {
        return interestService.getAllRates();
    }

    @PostMapping("/calculate")
    public InterestCalculationResponse calculate(@RequestBody InterestCalculationRequest request) {
        return interestService.calculate(request);
    }
}
