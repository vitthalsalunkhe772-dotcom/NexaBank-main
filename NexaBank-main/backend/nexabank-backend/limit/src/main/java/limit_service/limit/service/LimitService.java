package limit_service.limit.service;
import limit_service.limit.dto.LimitRequest;
import limit_service.limit.entity.TransactionLimit;
import limit_service.limit.repository.TransactionLimitRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service @RequiredArgsConstructor
public class LimitService {
    private final TransactionLimitRepository limitRepository;

    public TransactionLimit setLimit(LimitRequest request) {
        TransactionLimit limit = limitRepository
            .findByUserIdAndLimitType(request.getUserId(), request.getLimitType().toUpperCase())
            .orElse(new TransactionLimit());
        limit.setUserId(request.getUserId());
        limit.setLimitType(request.getLimitType().toUpperCase());
        limit.setMaxAmount(request.getMaxAmount());
        limit.setUsedAmount(limit.getUsedAmount() != null ? limit.getUsedAmount() : 0.0);
        limit.setRemainingAmount(request.getMaxAmount() - (limit.getUsedAmount() != null ? limit.getUsedAmount() : 0.0));
        limit.setResetCycle(request.getResetCycle() != null ? request.getResetCycle().toUpperCase() : "DAILY");
        limit.setUpdatedAt(LocalDateTime.now());
        if (limit.getLastResetAt() == null) limit.setLastResetAt(LocalDateTime.now());
        return limitRepository.save(limit);
    }

    public String checkLimit(Long userId, String limitType, Double amount) {
        TransactionLimit limit = limitRepository.findByUserIdAndLimitType(userId, limitType.toUpperCase())
            .orElseThrow(() -> new RuntimeException("No limit configured for " + limitType));
        if (amount > limit.getRemainingAmount())
            return "EXCEEDED: Remaining limit is " + limit.getRemainingAmount();
        return "ALLOWED: Remaining after this transaction: " + (limit.getRemainingAmount() - amount);
    }

    public TransactionLimit deductLimit(Long userId, String limitType, Double amount) {
        TransactionLimit limit = limitRepository.findByUserIdAndLimitType(userId, limitType.toUpperCase())
            .orElseThrow(() -> new RuntimeException("No limit configured"));
        if (amount > limit.getRemainingAmount()) throw new RuntimeException("Transaction exceeds limit");
        limit.setUsedAmount(limit.getUsedAmount() + amount);
        limit.setRemainingAmount(limit.getRemainingAmount() - amount);
        limit.setUpdatedAt(LocalDateTime.now());
        return limitRepository.save(limit);
    }

    public TransactionLimit resetLimit(Long userId, String limitType) {
        TransactionLimit limit = limitRepository.findByUserIdAndLimitType(userId, limitType.toUpperCase())
            .orElseThrow(() -> new RuntimeException("Limit not found"));
        limit.setUsedAmount(0.0);
        limit.setRemainingAmount(limit.getMaxAmount());
        limit.setLastResetAt(LocalDateTime.now());
        limit.setUpdatedAt(LocalDateTime.now());
        return limitRepository.save(limit);
    }

    public List<TransactionLimit> getByUserId(Long userId) { return limitRepository.findByUserId(userId); }
    public List<TransactionLimit> getAll() { return limitRepository.findAll(); }
}
