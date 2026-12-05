package report_service.report.controller;
import report_service.report.dto.ReportRequest;
import report_service.report.entity.Report;
import report_service.report.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/reports") @RequiredArgsConstructor
public class ReportController {
    private final ReportService reportService;

    @PostMapping("/request")
    public Report requestReport(@RequestBody ReportRequest request) { return reportService.requestReport(request); }

    @GetMapping("/{id}")
    public Report getById(@PathVariable Long id) { return reportService.getById(id); }

    @GetMapping("/user/{userId}")
    public List<Report> getByUserId(@PathVariable Long userId) { return reportService.getByUserId(userId); }

    @GetMapping("/user/{userId}/type/{type}")
    public List<Report> getByUserIdAndType(@PathVariable Long userId, @PathVariable String type) { return reportService.getByUserIdAndType(userId, type); }

    @GetMapping("/account/{accountId}")
    public List<Report> getByAccountId(@PathVariable Long accountId) { return reportService.getByAccountId(accountId); }

    @GetMapping("/status/{status}")
    public List<Report> getByStatus(@PathVariable String status) { return reportService.getByStatus(status); }

    @GetMapping
    public List<Report> getAll() { return reportService.getAll(); }
}
