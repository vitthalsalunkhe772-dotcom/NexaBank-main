package audit_service.audit.kafka;

import audit_service.audit.entity.AuditLog;
import audit_service.audit.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class AuditEventConsumer {

    private final AuditLogRepository auditLogRepository;

    @KafkaListener(topics = "transaction-events", groupId = "audit-group")
    public void handleTransactionEvent(String message) {
        AuditLog log = new AuditLog();
        log.setServiceName("TRANSACTION");
        log.setAction("TRANSFER");
        log.setEntityType("Transaction");
        log.setRequestPayload(message);
        log.setResponseStatus("SUCCESS");
        log.setPerformedAt(LocalDateTime.now());
        auditLogRepository.save(log);
        System.out.println("[AUDIT] Transaction event logged: " + message);
    }

    @KafkaListener(topics = "payment-events", groupId = "audit-group")
    public void handlePaymentEvent(String message) {
        AuditLog log = new AuditLog();
        log.setServiceName("PAYMENT");
        log.setAction("PAYMENT_INITIATED");
        log.setEntityType("Payment");
        log.setRequestPayload(message);
        log.setResponseStatus("SUCCESS");
        log.setPerformedAt(LocalDateTime.now());
        auditLogRepository.save(log);
        System.out.println("[AUDIT] Payment event logged: " + message);
    }
}
