package statement_service.statement.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import statement_service.statement.dto.StatementRequest;
import statement_service.statement.entity.Statement;
import statement_service.statement.repository.StatementRepository;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StatementService {

    private final StatementRepository statementRepository;

    public Statement addEntry(StatementRequest request) {
        Statement statement = new Statement();
        statement.setUserId(request.getUserId());
        statement.setAccountId(request.getAccountId());
        statement.setTransactionType(request.getTransactionType());
        statement.setCategory(request.getCategory());
        statement.setAmount(request.getAmount());
        statement.setBalanceAfter(request.getBalanceAfter());
        statement.setDescription(request.getDescription());
        statement.setReferenceId(request.getReferenceId());
        statement.setTransactionDate(LocalDateTime.now());
        statement.setStatus(request.getStatus() != null ? request.getStatus() : "SUCCESS");
        return statementRepository.save(statement);
    }

    public List<Statement> getByUser(Long userId) {
        return statementRepository.findByUserId(userId);
    }

    public List<Statement> getByAccount(Long accountId) {
        return statementRepository.findByAccountId(accountId);
    }

    public List<Statement> getByUserAndType(Long userId, String type) {
        return statementRepository.findByUserIdAndTransactionType(userId, type);
    }

    public List<Statement> getByCategory(String category) {
        return statementRepository.findByCategory(category);
    }

    public List<Statement> getByDateRange(Long accountId, LocalDateTime from, LocalDateTime to) {
        return statementRepository.findByAccountIdAndTransactionDateBetween(accountId, from, to);
    }

    public Map<String, Object> getSummary(Long userId) {
        List<Statement> all = statementRepository.findByUserId(userId);
        double totalCredit = all.stream()
                .filter(s -> s.getTransactionType().equals("CREDIT"))
                .mapToDouble(Statement::getAmount).sum();
        double totalDebit = all.stream()
                .filter(s -> s.getTransactionType().equals("DEBIT"))
                .mapToDouble(Statement::getAmount).sum();
        Map<String, Object> summary = new HashMap<>();
        summary.put("userId", userId);
        summary.put("totalTransactions", all.size());
        summary.put("totalCredit", totalCredit);
        summary.put("totalDebit", totalDebit);
        summary.put("netBalance", totalCredit - totalDebit);
        return summary;
    }

    public List<Statement> getAll() {
        return statementRepository.findAll();
    }

    public void deleteEntry(Long id) {
        statementRepository.deleteById(id);
    }
}
