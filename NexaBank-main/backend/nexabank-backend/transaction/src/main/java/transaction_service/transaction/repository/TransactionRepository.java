package transaction_service.transaction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import transaction_service.transaction.entity.Transaction;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByStatus(String status);
}
