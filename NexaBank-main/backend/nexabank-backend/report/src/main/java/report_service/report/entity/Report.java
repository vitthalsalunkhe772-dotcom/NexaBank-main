package report_service.report.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="reports")
public class Report {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long accountId;
    private String reportType;      // MONTHLY_STATEMENT, ANNUAL_STATEMENT, TAX_STATEMENT, TRANSACTION_HISTORY
    private String format;          // PDF, CSV, EXCEL
    private String status;          // REQUESTED, PROCESSING, COMPLETED, FAILED
    private String reportPeriod;    // e.g. "2024-01" or "2024"
    private String downloadUrl;
    private String generatedBy;
    private LocalDateTime requestedAt;
    private LocalDateTime generatedAt;
}
