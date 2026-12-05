package audit_service.audit.controller;

import audit_service.audit.dto.AuditLogRequest;
import audit_service.audit.entity.AuditLog;
import audit_service.audit.service.AuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @PostMapping("/log")
    public AuditLog logEvent(@RequestBody AuditLogRequest request) {
        return auditService.logEvent(request);
    }

    @GetMapping("/{id}")
    public AuditLog getById(@PathVariable Long id) {
        return auditService.getById(id);
    }

    @GetMapping("/user/{userId}")
    public List<AuditLog> getByUserId(@PathVariable Long userId) {
        return auditService.getByUserId(userId);
    }

    @GetMapping("/service/{serviceName}")
    public List<AuditLog> getByService(@PathVariable String serviceName) {
        return auditService.getByService(serviceName);
    }

    @GetMapping("/action/{action}")
    public List<AuditLog> getByAction(@PathVariable String action) {
        return auditService.getByAction(action);
    }

    @GetMapping("/entity/{entityType}/{entityId}")
    public List<AuditLog> getByEntity(@PathVariable String entityType, @PathVariable Long entityId) {
        return auditService.getByEntity(entityType, entityId);
    }

    @GetMapping("/status/{status}")
    public List<AuditLog> getByStatus(@PathVariable String status) {
        return auditService.getByStatus(status);
    }

    @GetMapping("/range")
    public List<AuditLog> getByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return auditService.getByDateRange(from, to);
    }

    @GetMapping
    public List<AuditLog> getAllLogs() {
        return auditService.getAllLogs();
    }
}
