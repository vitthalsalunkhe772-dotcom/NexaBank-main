package report_service.report.service;
import report_service.report.dto.ReportRequest;
import report_service.report.entity.Report;
import report_service.report.repository.ReportRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service @RequiredArgsConstructor
public class ReportService {
    private final ReportRepository reportRepository;

    public Report requestReport(ReportRequest request) {
        Report report = new Report();
        report.setUserId(request.getUserId());
        report.setAccountId(request.getAccountId());
        report.setReportType(request.getReportType().toUpperCase());
        report.setFormat(request.getFormat() != null ? request.getFormat().toUpperCase() : "PDF");
        report.setReportPeriod(request.getReportPeriod());
        report.setStatus("REQUESTED");
        report.setRequestedAt(LocalDateTime.now());
        report = reportRepository.save(report);
        // Simulate async generation
        report.setStatus("COMPLETED");
        report.setDownloadUrl("/reports/download/" + report.getId() + "." + report.getFormat().toLowerCase());
        report.setGeneratedAt(LocalDateTime.now());
        return reportRepository.save(report);
    }

    public Report getById(Long id) {
        return reportRepository.findById(id).orElseThrow(() -> new RuntimeException("Report not found"));
    }
    public List<Report> getByUserId(Long userId) { return reportRepository.findByUserId(userId); }
    public List<Report> getByUserIdAndType(Long userId, String type) { return reportRepository.findByUserIdAndReportType(userId, type.toUpperCase()); }
    public List<Report> getByAccountId(Long accountId) { return reportRepository.findByAccountId(accountId); }
    public List<Report> getByStatus(String status) { return reportRepository.findByStatus(status.toUpperCase()); }
    public List<Report> getAll() { return reportRepository.findAll(); }
}
