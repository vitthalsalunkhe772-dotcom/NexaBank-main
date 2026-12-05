package audit_service.audit.repository;

import audit_service.audit.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
    List<AuditLog> findByUserId(Long userId);
    List<AuditLog> findByServiceName(String serviceName);
    List<AuditLog> findByAction(String action);
    List<AuditLog> findByEntityTypeAndEntityId(String entityType, Long entityId);
    List<AuditLog> findByResponseStatus(String responseStatus);
    List<AuditLog> findByPerformedAtBetween(LocalDateTime from, LocalDateTime to);
}
