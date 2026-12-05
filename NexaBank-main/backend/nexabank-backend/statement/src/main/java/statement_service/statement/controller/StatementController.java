package statement_service.statement.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import statement_service.statement.dto.StatementRequest;
import statement_service.statement.entity.Statement;
import statement_service.statement.service.StatementService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/statements")
@RequiredArgsConstructor
public class StatementController {

    private final StatementService statementService;

    @PostMapping("/add")
    public Statement addEntry(@RequestBody StatementRequest request) {
        return statementService.addEntry(request);
    }

    @GetMapping("/user/{userId}")
    public List<Statement> getByUser(@PathVariable Long userId) {
        return statementService.getByUser(userId);
    }

    @GetMapping("/account/{accountId}")
    public List<Statement> getByAccount(@PathVariable Long accountId) {
        return statementService.getByAccount(accountId);
    }

    @GetMapping("/user/{userId}/type/{type}")
    public List<Statement> getByUserAndType(@PathVariable Long userId, @PathVariable String type) {
        return statementService.getByUserAndType(userId, type);
    }

    @GetMapping("/category/{category}")
    public List<Statement> getByCategory(@PathVariable String category) {
        return statementService.getByCategory(category);
    }

    @GetMapping("/account/{accountId}/range")
    public List<Statement> getByDateRange(
            @PathVariable Long accountId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {
        return statementService.getByDateRange(accountId, from, to);
    }

    @GetMapping("/user/{userId}/summary")
    public Map<String, Object> getSummary(@PathVariable Long userId) {
        return statementService.getSummary(userId);
    }

    @GetMapping
    public List<Statement> getAll() {
        return statementService.getAll();
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        statementService.deleteEntry(id);
        return "Statement entry deleted";
    }
}
