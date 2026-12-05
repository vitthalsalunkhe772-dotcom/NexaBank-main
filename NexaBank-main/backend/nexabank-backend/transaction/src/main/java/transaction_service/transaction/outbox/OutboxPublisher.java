package transaction_service.transaction.outbox;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

@Component
public class OutboxPublisher {

    private static final Logger log = Logger.getLogger(OutboxPublisher.class.getName());
    private static final int MAX_RETRIES = 5;

    private final OutboxEventRepository outboxEventRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public OutboxPublisher(OutboxEventRepository outboxEventRepository,
                           KafkaTemplate<String, String> kafkaTemplate) {
        this.outboxEventRepository = outboxEventRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void publishPendingEvents() {
        List<OutboxEvent> pending = outboxEventRepository
                .findByStatusAndRetryCountLessThan("PENDING", MAX_RETRIES);

        for (OutboxEvent event : pending) {
            try {
                kafkaTemplate.send(event.getTopic(), event.getPayload());
                event.setStatus("PUBLISHED");
                event.setProcessedAt(LocalDateTime.now());
                log.info("Outbox published event id=" + event.getId());
            } catch (Exception e) {
                event.setRetryCount(event.getRetryCount() + 1);
                if (event.getRetryCount() >= MAX_RETRIES) {
                    event.setStatus("FAILED");
                    log.severe("Outbox event id=" + event.getId() + " permanently failed");
                } else {
                    log.warning("Outbox event id=" + event.getId() + " retry " +
                                event.getRetryCount() + "/" + MAX_RETRIES);
                }
            }
            outboxEventRepository.save(event);
        }
    }
}
