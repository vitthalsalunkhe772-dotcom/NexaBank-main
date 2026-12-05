package statement_service.statement.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class StatementRequest {
    private Long userId;
    private Long accountId;
    private String transactionType;
    private String category;
    private Double amount;
    private Double balanceAfter;
    private String description;
    private String referenceId;
    private String status;
}
