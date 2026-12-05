package report_service.report.dto;
import lombok.Data;

@Data
public class ReportRequest {
    private Long userId;
    private Long accountId;
    private String reportType;
    private String format;
    private String reportPeriod;
}
