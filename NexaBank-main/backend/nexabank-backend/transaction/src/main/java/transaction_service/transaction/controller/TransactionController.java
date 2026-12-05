package transaction_service.transaction.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import transaction_service.transaction.dto.TransferRequest;
import transaction_service.transaction.entity.Transaction;
import transaction_service.transaction.service.TransactionService;

import java.util.Map;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/transfer")
    public ResponseEntity<Map<String, String>> transfer(
            @RequestHeader("Authorization") String token,
            @RequestBody TransferRequest request) {
        String message = transactionService.transfer(request, token);
        return ResponseEntity.ok(Map.of("message", message));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransaction(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.getTransaction(id));
    }

    @GetMapping
    public ResponseEntity<?> getAll() {
        return ResponseEntity.ok(transactionService.getAll());
    }
}
