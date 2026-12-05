package audit_service.audit.dto;

import lombok.Data;

@Data
public class AuditLogRequest {
    private Long userId;
    private String serviceName;
    private String action;
    private String entityType;
    private Long entityId;
    private String ipAddress;
    private String httpMethod;
    private String endpoint;
    private String requestPayload;
    private String responseStatus;
    private String failureReason;
}
