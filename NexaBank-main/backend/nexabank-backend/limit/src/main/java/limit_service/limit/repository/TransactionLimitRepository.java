package limit_service.limit.repository;
import limit_service.limit.entity.TransactionLimit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TransactionLimitRepository extends JpaRepository<TransactionLimit, Long> {
    List<TransactionLimit> findByUserId(Long userId);
    Optional<TransactionLimit> findByUserIdAndLimitType(Long userId, String limitType);
}
