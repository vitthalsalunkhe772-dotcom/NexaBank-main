package insurance_service.insurance.repository;
import insurance_service.insurance.entity.InsurancePolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface InsurancePolicyRepository extends JpaRepository<InsurancePolicy, Long> {
    List<InsurancePolicy> findByUserId(Long userId);
    Optional<InsurancePolicy> findByPolicyNumber(String policyNumber);
    List<InsurancePolicy> findByStatus(String status);
    List<InsurancePolicy> findByInsuranceType(String insuranceType);
    List<InsurancePolicy> findByUserIdAndStatus(Long userId, String status);
}
