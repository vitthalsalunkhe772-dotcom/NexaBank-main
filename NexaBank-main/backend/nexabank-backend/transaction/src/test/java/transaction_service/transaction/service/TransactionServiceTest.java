package transaction_service.transaction.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import transaction_service.transaction.client.AccountClient;
import transaction_service.transaction.dto.TransferRequest;
import transaction_service.transaction.entity.Transaction;
import transaction_service.transaction.outbox.OutboxEvent;
import transaction_service.transaction.outbox.OutboxEventRepository;
import transaction_service.transaction.repository.TransactionRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock private TransactionRepository transactionRepository;
    @Mock private OutboxEventRepository outboxEventRepository;
    @Mock private AccountClient accountClient;

    @InjectMocks private TransactionService transactionService;

    private TransferRequest req;

    @BeforeEach
    void setUp() {
        req = new TransferRequest();
        req.setFromAccount(1L);
        req.setToAccount(2L);
        req.setAmount(500.0);
        when(transactionRepository.save(any())).thenAnswer(inv -> {
            Transaction tx = inv.getArgument(0);
            tx.setId(99L);
            return tx;
        });
        when(outboxEventRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));
    }

    @Test
    void transfer_success_savesTransactionAndOutboxEvent() {
        when(accountClient.getBalance(1L, "token")).thenReturn(1000.0);
        when(accountClient.getBalance(2L, "token")).thenReturn(200.0);
        String result = transactionService.transfer(req, "token");
        assertThat(result).contains("successful");
        verify(accountClient).updateBalance(1L, 500.0, "token");
        verify(accountClient).updateBalance(2L, 700.0, "token");
        ArgumentCaptor<Transaction> txCap = ArgumentCaptor.forClass(Transaction.class);
        verify(transactionRepository).save(txCap.capture());
        assertThat(txCap.getValue().getStatus()).isEqualTo("SUCCESS");
        ArgumentCaptor<OutboxEvent> evCap = ArgumentCaptor.forClass(OutboxEvent.class);
        verify(outboxEventRepository).save(evCap.capture());
        assertThat(evCap.getValue().getTopic()).isEqualTo("transaction-events");
        assertThat(evCap.getValue().getStatus()).isEqualTo("PENDING");
    }

    @Test
    void transfer_insufficientBalance_throws() {
        when(accountClient.getBalance(1L, "token")).thenReturn(100.0);
        assertThatThrownBy(() -> transactionService.transfer(req, "token"))
            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("Insufficient");
        verify(transactionRepository, never()).save(any());
    }

    @Test
    void transfer_sameAccount_throws() {
        req.setToAccount(1L);
        assertThatThrownBy(() -> transactionService.transfer(req, "token"))
            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("same account");
    }

    @Test
    void transfer_negativeAmount_throws() {
        req.setAmount(-100.0);
        assertThatThrownBy(() -> transactionService.transfer(req, "token"))
            .isInstanceOf(IllegalArgumentException.class).hasMessageContaining("positive");
    }

    @Test
    void getTransaction_notFound_throws() {
        when(transactionRepository.findById(999L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> transactionService.getTransaction(999L))
            .isInstanceOf(RuntimeException.class).hasMessageContaining("not found");
    }
}
