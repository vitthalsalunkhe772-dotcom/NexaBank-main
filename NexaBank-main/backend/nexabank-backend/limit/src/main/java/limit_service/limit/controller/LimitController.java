package limit_service.limit.controller;
import limit_service.limit.dto.LimitRequest;
import limit_service.limit.entity.TransactionLimit;
import limit_service.limit.service.LimitService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/limits") @RequiredArgsConstructor
public class LimitController {
    private final LimitService limitService;

    @PostMapping("/set")
    public TransactionLimit setLimit(@RequestBody LimitRequest request) { return limitService.setLimit(request); }

    @GetMapping("/check")
    public String checkLimit(@RequestParam Long userId, @RequestParam String limitType, @RequestParam Double amount) { return limitService.checkLimit(userId, limitType, amount); }

    @PutMapping("/deduct")
    public TransactionLimit deductLimit(@RequestParam Long userId, @RequestParam String limitType, @RequestParam Double amount) { return limitService.deductLimit(userId, limitType, amount); }

    @PutMapping("/reset")
    public TransactionLimit resetLimit(@RequestParam Long userId, @RequestParam String limitType) { return limitService.resetLimit(userId, limitType); }

    @GetMapping("/user/{userId}")
    public List<TransactionLimit> getByUserId(@PathVariable Long userId) { return limitService.getByUserId(userId); }

    @GetMapping
    public List<TransactionLimit> getAll() { return limitService.getAll(); }
}
