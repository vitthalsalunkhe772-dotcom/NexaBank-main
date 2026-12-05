package fee_service.fee.repository;
import fee_service.fee.entity.FeeConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeeConfigRepository extends JpaRepository<FeeConfig, Long> {
    List<FeeConfig> findByFeeType(String feeType);
    List<FeeConfig> findByStatus(String status);
    List<FeeConfig> findByApplicableTo(String applicableTo);
}
