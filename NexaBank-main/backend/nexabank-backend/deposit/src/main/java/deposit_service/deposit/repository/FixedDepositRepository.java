package deposit_service.deposit.repository;
import deposit_service.deposit.entity.FixedDeposit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface FixedDepositRepository extends JpaRepository<FixedDeposit, Long> {
    List<FixedDeposit> findByUserId(Long userId);
    List<FixedDeposit> findByAccountId(Long accountId);
    Optional<FixedDeposit> findByFdNumber(String fdNumber);
    List<FixedDeposit> findByStatus(String status);
    List<FixedDeposit> findByUserIdAndStatus(Long userId, String status);
}
