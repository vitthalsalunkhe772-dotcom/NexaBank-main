package deposit_service.deposit.controller;
import deposit_service.deposit.dto.DepositRequest;
import deposit_service.deposit.entity.FixedDeposit;
import deposit_service.deposit.service.DepositService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/deposits") @RequiredArgsConstructor
public class DepositController {
    private final DepositService depositService;

    @PostMapping("/create")
    public FixedDeposit createFd(@RequestBody DepositRequest request) { return depositService.createFd(request); }

    @PutMapping("/{id}/close")
    public FixedDeposit prematureClose(@PathVariable Long id) { return depositService.prematureClose(id); }

    @PutMapping("/{id}/renew")
    public FixedDeposit renewFd(@PathVariable Long id) { return depositService.renewFd(id); }

    @GetMapping("/{id}")
    public FixedDeposit getById(@PathVariable Long id) { return depositService.getById(id); }

    @GetMapping("/user/{userId}")
    public List<FixedDeposit> getByUserId(@PathVariable Long userId) { return depositService.getByUserId(userId); }

    @GetMapping("/user/{userId}/active")
    public List<FixedDeposit> getActiveByUserId(@PathVariable Long userId) { return depositService.getActiveByUserId(userId); }

    @GetMapping("/status/{status}")
    public List<FixedDeposit> getByStatus(@PathVariable String status) { return depositService.getByStatus(status); }

    @GetMapping
    public List<FixedDeposit> getAll() { return depositService.getAll(); }
}
