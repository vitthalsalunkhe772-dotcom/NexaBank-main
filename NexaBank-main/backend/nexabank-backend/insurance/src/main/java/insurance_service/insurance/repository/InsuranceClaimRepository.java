package insurance_service.insurance.repository;
import insurance_service.insurance.entity.InsuranceClaim;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InsuranceClaimRepository extends JpaRepository<InsuranceClaim, Long> {
    List<InsuranceClaim> findByPolicyId(Long policyId);
    List<InsuranceClaim> findByUserId(Long userId);
    List<InsuranceClaim> findByStatus(String status);
}
