package fraud_service.fraud.repository;
import fraud_service.fraud.entity.FraudAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FraudAlertRepository extends JpaRepository<FraudAlert, Long> {
    List<FraudAlert> findByUserId(Long userId);
    List<FraudAlert> findByAccountId(Long accountId);
    List<FraudAlert> findBySeverity(String severity);
    List<FraudAlert> findByStatus(String status);
    List<FraudAlert> findByAlertType(String alertType);
    long countByUserIdAndStatus(Long userId, String status);
}
