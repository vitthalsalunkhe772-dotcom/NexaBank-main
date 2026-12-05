package insurance_service.insurance.service;
import insurance_service.insurance.dto.ClaimRequest;
import insurance_service.insurance.dto.PolicyRequest;
import insurance_service.insurance.entity.InsuranceClaim;
import insurance_service.insurance.entity.InsurancePolicy;
import insurance_service.insurance.repository.InsuranceClaimRepository;
import insurance_service.insurance.repository.InsurancePolicyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service @RequiredArgsConstructor
public class InsuranceService {
    private final InsurancePolicyRepository policyRepository;
    private final InsuranceClaimRepository claimRepository;

    public InsurancePolicy createPolicy(PolicyRequest request) {
        InsurancePolicy policy = new InsurancePolicy();
        policy.setUserId(request.getUserId());
        policy.setAccountId(request.getAccountId());
        policy.setPolicyNumber("POL" + String.format("%010d", new Random().nextLong(10000000000L)));
        policy.setInsuranceType(request.getInsuranceType().toUpperCase());
        policy.setPlanName(request.getPlanName());
        policy.setSumAssured(request.getSumAssured());
        policy.setPremiumAmount(request.getPremiumAmount());
        policy.setPremiumFrequency(request.getPremiumFrequency().toUpperCase());
        policy.setStatus("ACTIVE");
        policy.setStartDate(request.getStartDate());
        policy.setEndDate(request.getEndDate());
        policy.setNextPremiumDue(request.getStartDate().plusMonths(
            request.getPremiumFrequency().equalsIgnoreCase("MONTHLY") ? 1 :
            request.getPremiumFrequency().equalsIgnoreCase("QUARTERLY") ? 3 : 12));
        policy.setNomineeNname(request.getNomineeName());
        policy.setNomineeRelation(request.getNomineeRelation());
        policy.setCreatedAt(LocalDateTime.now());
        return policyRepository.save(policy);
    }

    public InsurancePolicy cancelPolicy(Long id) {
        InsurancePolicy policy = getPolicyById(id);
        if (policy.getStatus().equals("CANCELLED")) throw new RuntimeException("Policy already cancelled");
        policy.setStatus("CANCELLED");
        policy.setUpdatedAt(LocalDateTime.now());
        return policyRepository.save(policy);
    }

    public InsuranceClaim submitClaim(ClaimRequest request) {
        InsurancePolicy policy = getPolicyById(request.getPolicyId());
        if (!policy.getStatus().equals("ACTIVE")) throw new RuntimeException("Policy is not active");
        InsuranceClaim claim = new InsuranceClaim();
        claim.setPolicyId(request.getPolicyId());
        claim.setUserId(request.getUserId());
        claim.setClaimNumber("CLM" + String.format("%08d", new Random().nextInt(100000000)));
        claim.setClaimType(request.getClaimType());
        claim.setClaimAmount(request.getClaimAmount());
        claim.setDescription(request.getDescription());
        claim.setStatus("SUBMITTED");
        claim.setSubmittedAt(LocalDateTime.now());
        return claimRepository.save(claim);
    }

    public InsuranceClaim approveClaim(Long claimId, Double approvedAmount) {
        InsuranceClaim claim = claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found"));
        claim.setStatus("APPROVED");
        claim.setApprovedAmount(approvedAmount);
        claim.setResolvedAt(LocalDateTime.now());
        return claimRepository.save(claim);
    }

    public InsuranceClaim rejectClaim(Long claimId, String reason) {
        InsuranceClaim claim = claimRepository.findById(claimId).orElseThrow(() -> new RuntimeException("Claim not found"));
        claim.setStatus("REJECTED");
        claim.setRejectionReason(reason);
        claim.setResolvedAt(LocalDateTime.now());
        return claimRepository.save(claim);
    }

    public InsurancePolicy getPolicyById(Long id) { return policyRepository.findById(id).orElseThrow(() -> new RuntimeException("Policy not found")); }
    public List<InsurancePolicy> getPoliciesByUserId(Long userId) { return policyRepository.findByUserId(userId); }
    public List<InsurancePolicy> getPoliciesByType(String type) { return policyRepository.findByInsuranceType(type.toUpperCase()); }
    public List<InsurancePolicy> getPoliciesByStatus(String status) { return policyRepository.findByStatus(status.toUpperCase()); }
    public List<InsurancePolicy> getAllPolicies() { return policyRepository.findAll(); }
    public List<InsuranceClaim> getClaimsByUserId(Long userId) { return claimRepository.findByUserId(userId); }
    public List<InsuranceClaim> getClaimsByPolicy(Long policyId) { return claimRepository.findByPolicyId(policyId); }
    public List<InsuranceClaim> getClaimsByStatus(String status) { return claimRepository.findByStatus(status.toUpperCase()); }
    public List<InsuranceClaim> getAllClaims() { return claimRepository.findAll(); }
}
