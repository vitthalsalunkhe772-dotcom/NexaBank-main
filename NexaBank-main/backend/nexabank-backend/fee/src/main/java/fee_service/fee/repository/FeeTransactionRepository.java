package fee_service.fee.repository;
import fee_service.fee.entity.FeeTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeeTransactionRepository extends JpaRepository<FeeTransaction, Long> {
    List<FeeTransaction> findByUserId(Long userId);
    List<FeeTransaction> findByAccountId(Long accountId);
    List<FeeTransaction> findByStatus(String status);
}
