package forex_service.forex.repository;
import forex_service.forex.entity.ForexTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ForexTransactionRepository extends JpaRepository<ForexTransaction, Long> {
    List<ForexTransaction> findByUserId(Long userId);
    List<ForexTransaction> findByStatus(String status);
}
