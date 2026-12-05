package beneficiary_service.beneficiary.repository;
import beneficiary_service.beneficiary.entity.Beneficiary;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {
    List<Beneficiary> findByUserId(Long userId);
    List<Beneficiary> findByUserIdAndStatus(Long userId, String status);
    Optional<Beneficiary> findByUserIdAndAccountNumber(Long userId, String accountNumber);
    List<Beneficiary> findByStatus(String status);
}
