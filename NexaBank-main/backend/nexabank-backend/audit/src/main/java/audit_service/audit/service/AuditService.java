package audit_service.audit.service;

import audit_service.audit.dto.AuditLogRequest;
import audit_service.audit.entity.AuditLog;
import audit_service.audit.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditLog logEvent(AuditLogRequest request) {
        AuditLog log = new AuditLog();
        log.setUserId(request.getUserId());
        log.setServiceName(request.getServiceName() != null ? request.getServiceName().toUpperCase() : null);
        log.setAction(request.getAction() != null ? request.getAction().toUpperCase() : null);
        log.setEntityType(request.getEntityType());
        log.setEntityId(request.getEntityId());
        log.setIpAddress(request.getIpAddress());
        log.setHttpMethod(request.getHttpMethod() != null ? request.getHttpMethod().toUpperCase() : null);
        log.setEndpoint(request.getEndpoint());
        log.setRequestPayload(request.getRequestPayload());
        log.setResponseStatus(request.getResponseStatus() != null ? request.getResponseStatus().toUpperCase() : "SUCCESS");
        log.setFailureReason(request.getFailureReason());
        log.setPerformedAt(LocalDateTime.now());
        return auditLogRepository.save(log);
    }

    public AuditLog getById(Long id) {
        return auditLogRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Audit log not found with id: " + id));
    }

    public List<AuditLog> getByUserId(Long userId) {
        return auditLogRepository.findByUserId(userId);
    }

    public List<AuditLog> getByService(String serviceName) {
        return auditLogRepository.findByServiceName(serviceName.toUpperCase());
    }

    public List<AuditLog> getByAction(String action) {
        return auditLogRepository.findByAction(action.toUpperCase());
    }

    public List<AuditLog> getByEntity(String entityType, Long entityId) {
        return auditLogRepository.findByEntityTypeAndEntityId(entityType, entityId);
    }

    public List<AuditLog> getByStatus(String status) {
        return auditLogRepository.findByResponseStatus(status.toUpperCase());
    }

    public List<AuditLog> getByDateRange(LocalDateTime from, LocalDateTime to) {
        return auditLogRepository.findByPerformedAtBetween(from, to);
    }

    public List<AuditLog> getAllLogs() {
        return auditLogRepository.findAll();
    }
}
