package report_service.report.repository;
import report_service.report.entity.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReportRepository extends JpaRepository<Report, Long> {
    List<Report> findByUserId(Long userId);
    List<Report> findByUserIdAndReportType(Long userId, String reportType);
    List<Report> findByStatus(String status);
    List<Report> findByAccountId(Long accountId);
}
