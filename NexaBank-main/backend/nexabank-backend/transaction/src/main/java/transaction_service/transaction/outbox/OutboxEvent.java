package transaction_service.transaction.outbox;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "outbox_events")
public class OutboxEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String topic;

    @Column(columnDefinition = "TEXT")
    private String payload;

    private String status;
    private int retryCount;
    private LocalDateTime createdAt;
    private LocalDateTime processedAt;

    public OutboxEvent() {}

    public OutboxEvent(String topic, String payload) {
        this.topic      = topic;
        this.payload    = payload;
        this.status     = "PENDING";
        this.retryCount = 0;
        this.createdAt  = LocalDateTime.now();
    }

    public Long getId()                        { return id; }
    public void setId(Long id)                 { this.id = id; }

    public String getTopic()                   { return topic; }
    public void setTopic(String topic)         { this.topic = topic; }

    public String getPayload()                 { return payload; }
    public void setPayload(String payload)     { this.payload = payload; }

    public String getStatus()                  { return status; }
    public void setStatus(String status)       { this.status = status; }

    public int getRetryCount()                 { return retryCount; }
    public void setRetryCount(int retryCount)  { this.retryCount = retryCount; }

    public LocalDateTime getCreatedAt()                    { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt)      { this.createdAt = createdAt; }

    public LocalDateTime getProcessedAt()                  { return processedAt; }
    public void setProcessedAt(LocalDateTime processedAt)  { this.processedAt = processedAt; }
}
