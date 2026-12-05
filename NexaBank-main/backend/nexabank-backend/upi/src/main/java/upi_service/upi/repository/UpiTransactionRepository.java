package upi_service.upi.repository;
import upi_service.upi.entity.UpiTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UpiTransactionRepository extends JpaRepository<UpiTransaction, Long> {
    List<UpiTransaction> findByUserId(Long userId);
    List<UpiTransaction> findBySenderVpa(String senderVpa);
    Optional<UpiTransaction> findByTransactionRef(String transactionRef);
    List<UpiTransaction> findByStatus(String status);
    List<UpiTransaction> findByPaymentMode(String paymentMode);
}
