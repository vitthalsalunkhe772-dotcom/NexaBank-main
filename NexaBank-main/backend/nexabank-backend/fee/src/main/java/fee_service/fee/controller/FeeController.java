package fee_service.fee.controller;
import fee_service.fee.dto.FeeChargeRequest;
import fee_service.fee.dto.FeeConfigRequest;
import fee_service.fee.entity.FeeConfig;
import fee_service.fee.entity.FeeTransaction;
import fee_service.fee.service.FeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/fees") @RequiredArgsConstructor
public class FeeController {
    private final FeeService feeService;

    @PostMapping("/config")
    public FeeConfig createConfig(@RequestBody FeeConfigRequest request) { return feeService.createFeeConfig(request); }

    @PutMapping("/config/{id}/deactivate")
    public FeeConfig deactivateConfig(@PathVariable Long id) { return feeService.deactivateConfig(id); }

    @GetMapping("/config/{id}")
    public FeeConfig getConfigById(@PathVariable Long id) { return feeService.getConfigById(id); }

    @GetMapping("/config/type/{type}")
    public List<FeeConfig> getConfigByType(@PathVariable String type) { return feeService.getConfigByType(type); }

    @GetMapping("/config/active")
    public List<FeeConfig> getActiveConfigs() { return feeService.getActiveConfigs(); }

    @PostMapping("/charge")
    public FeeTransaction chargeFee(@RequestBody FeeChargeRequest request) { return feeService.chargeFee(request); }

    @PutMapping("/{id}/waive")
    public FeeTransaction waiveFee(@PathVariable Long id, @RequestParam String reason) { return feeService.waiveFee(id, reason); }

    @GetMapping("/user/{userId}")
    public List<FeeTransaction> getFeesByUserId(@PathVariable Long userId) { return feeService.getFeesByUserId(userId); }

    @GetMapping("/account/{accountId}")
    public List<FeeTransaction> getFeesByAccountId(@PathVariable Long accountId) { return feeService.getFeesByAccountId(accountId); }

    @GetMapping
    public List<FeeTransaction> getAllFees() { return feeService.getAllFees(); }
}
