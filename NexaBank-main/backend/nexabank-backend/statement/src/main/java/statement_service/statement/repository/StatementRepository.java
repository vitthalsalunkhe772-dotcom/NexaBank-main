package statement_service.statement.repository;

import statement_service.statement.entity.Statement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface StatementRepository extends JpaRepository<Statement, Long> {
    List<Statement> findByUserId(Long userId);
    List<Statement> findByAccountId(Long accountId);
    List<Statement> findByUserIdAndTransactionType(Long userId, String transactionType);
    List<Statement> findByAccountIdAndTransactionDateBetween(Long accountId, LocalDateTime from, LocalDateTime to);
    List<Statement> findByCategory(String category);
}
