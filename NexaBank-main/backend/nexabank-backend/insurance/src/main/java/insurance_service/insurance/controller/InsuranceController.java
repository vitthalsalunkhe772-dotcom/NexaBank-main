package insurance_service.insurance.controller;
import insurance_service.insurance.dto.ClaimRequest;
import insurance_service.insurance.dto.PolicyRequest;
import insurance_service.insurance.entity.InsuranceClaim;
import insurance_service.insurance.entity.InsurancePolicy;
import insurance_service.insurance.service.InsuranceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/insurance") @RequiredArgsConstructor
public class InsuranceController {
    private final InsuranceService insuranceService;

    @PostMapping("/policy/create")
    public InsurancePolicy createPolicy(@RequestBody PolicyRequest request) { return insuranceService.createPolicy(request); }

    @PutMapping("/policy/{id}/cancel")
    public InsurancePolicy cancelPolicy(@PathVariable Long id) { return insuranceService.cancelPolicy(id); }

    @GetMapping("/policy/{id}")
    public InsurancePolicy getPolicyById(@PathVariable Long id) { return insuranceService.getPolicyById(id); }

    @GetMapping("/policy/user/{userId}")
    public List<InsurancePolicy> getPoliciesByUserId(@PathVariable Long userId) { return insuranceService.getPoliciesByUserId(userId); }

    @GetMapping("/policy/type/{type}")
    public List<InsurancePolicy> getPoliciesByType(@PathVariable String type) { return insuranceService.getPoliciesByType(type); }

    @GetMapping("/policy/status/{status}")
    public List<InsurancePolicy> getPoliciesByStatus(@PathVariable String status) { return insuranceService.getPoliciesByStatus(status); }

    @GetMapping("/policy")
    public List<InsurancePolicy> getAllPolicies() { return insuranceService.getAllPolicies(); }

    @PostMapping("/claim/submit")
    public InsuranceClaim submitClaim(@RequestBody ClaimRequest request) { return insuranceService.submitClaim(request); }

    @PutMapping("/claim/{id}/approve")
    public InsuranceClaim approveClaim(@PathVariable Long id, @RequestParam Double approvedAmount) { return insuranceService.approveClaim(id, approvedAmount); }

    @PutMapping("/claim/{id}/reject")
    public InsuranceClaim rejectClaim(@PathVariable Long id, @RequestParam String reason) { return insuranceService.rejectClaim(id, reason); }

    @GetMapping("/claim/user/{userId}")
    public List<InsuranceClaim> getClaimsByUserId(@PathVariable Long userId) { return insuranceService.getClaimsByUserId(userId); }

    @GetMapping("/claim/policy/{policyId}")
    public List<InsuranceClaim> getClaimsByPolicy(@PathVariable Long policyId) { return insuranceService.getClaimsByPolicy(policyId); }

    @GetMapping("/claim/status/{status}")
    public List<InsuranceClaim> getClaimsByStatus(@PathVariable String status) { return insuranceService.getClaimsByStatus(status); }

    @GetMapping("/claim")
    public List<InsuranceClaim> getAllClaims() { return insuranceService.getAllClaims(); }
}
