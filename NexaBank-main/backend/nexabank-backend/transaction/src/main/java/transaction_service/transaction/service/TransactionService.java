package transaction_service.transaction.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import transaction_service.transaction.client.AccountClient;
import transaction_service.transaction.dto.TransferRequest;
import transaction_service.transaction.entity.Transaction;
import transaction_service.transaction.outbox.OutboxEvent;
import transaction_service.transaction.outbox.OutboxEventRepository;
import transaction_service.transaction.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;

@Service
public class TransactionService {

    private static final Logger log = Logger.getLogger(TransactionService.class.getName());
    private static final String TOPIC = "transaction-events";

    private final TransactionRepository transactionRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final AccountClient accountClient;

    public TransactionService(TransactionRepository transactionRepository,
                               OutboxEventRepository outboxEventRepository,
                               AccountClient accountClient) {
        this.transactionRepository = transactionRepository;
        this.outboxEventRepository = outboxEventRepository;
        this.accountClient = accountClient;
    }

    @Transactional
    public String transfer(TransferRequest request, String token) {
        if (request.getFromAccount() == null || request.getToAccount() == null)
            throw new IllegalArgumentException("Account IDs must not be null");
        if (request.getFromAccount().equals(request.getToAccount()))
            throw new IllegalArgumentException("Cannot transfer to the same account");
        if (request.getAmount() == null || request.getAmount() <= 0)
            throw new IllegalArgumentException("Transfer amount must be positive");

        Double senderBalance = accountClient.getBalance(request.getFromAccount(), token);
        if (senderBalance == null || senderBalance < request.getAmount())
            throw new IllegalArgumentException("Insufficient balance. Available: " + senderBalance);

        accountClient.updateBalance(request.getFromAccount(), senderBalance - request.getAmount(), token);
        Double receiverBalance = accountClient.getBalance(request.getToAccount(), token);
        accountClient.updateBalance(request.getToAccount(), receiverBalance + request.getAmount(), token);

        Transaction tx = new Transaction();
        tx.setFromAccount(request.getFromAccount());
        tx.setToAccount(request.getToAccount());
        tx.setAmount(request.getAmount());
        tx.setStatus("SUCCESS");
        tx.setCreatedAt(LocalDateTime.now());
        transactionRepository.save(tx);

        String payload = String.format(
            "{\"type\":\"TRANSFER\",\"txId\":%d,\"from\":%d,\"to\":%d,\"amount\":%.2f,\"status\":\"SUCCESS\",\"time\":\"%s\"}",
            tx.getId(), request.getFromAccount(), request.getToAccount(),
            request.getAmount(), LocalDateTime.now());
        outboxEventRepository.save(new OutboxEvent(TOPIC, payload));

        log.info("Transfer SUCCESS txId=" + tx.getId());
        return "Transfer successful. Transaction ID: " + tx.getId();
    }

    public Transaction getTransaction(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found: " + id));
    }

    public List<Transaction> getAll() {
        return transactionRepository.findAll();
    }
}
