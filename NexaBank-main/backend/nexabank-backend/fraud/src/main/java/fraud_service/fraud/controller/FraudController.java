package fraud_service.fraud.controller;
import fraud_service.fraud.dto.FraudAlertRequest;
import fraud_service.fraud.dto.ResolutionRequest;
import fraud_service.fraud.entity.BlacklistedIp;
import fraud_service.fraud.entity.FraudAlert;
import fraud_service.fraud.service.FraudService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/fraud") @RequiredArgsConstructor
public class FraudController {
    private final FraudService fraudService;

    @PostMapping("/alert")
    public FraudAlert raiseAlert(@RequestBody FraudAlertRequest request) { return fraudService.raiseAlert(request); }

    @PutMapping("/alert/{id}/resolve")
    public FraudAlert resolveAlert(@PathVariable Long id, @RequestBody ResolutionRequest request) { return fraudService.resolveAlert(id, request); }

    @GetMapping("/alert/{id}")
    public FraudAlert getById(@PathVariable Long id) { return fraudService.getById(id); }

    @GetMapping("/alert/user/{userId}")
    public List<FraudAlert> getByUserId(@PathVariable Long userId) { return fraudService.getByUserId(userId); }

    @GetMapping("/alert/severity/{severity}")
    public List<FraudAlert> getBySeverity(@PathVariable String severity) { return fraudService.getBySeverity(severity); }

    @GetMapping("/alert/status/{status}")
    public List<FraudAlert> getByStatus(@PathVariable String status) { return fraudService.getByStatus(status); }

    @GetMapping("/alert/type/{type}")
    public List<FraudAlert> getByAlertType(@PathVariable String type) { return fraudService.getByAlertType(type); }

    @GetMapping("/alert")
    public List<FraudAlert> getAllAlerts() { return fraudService.getAllAlerts(); }

    @GetMapping("/ip/check")
    public String checkIp(@RequestParam String ipAddress) { return fraudService.checkIp(ipAddress); }

    @PostMapping("/ip/blacklist")
    public BlacklistedIp blacklistIp(@RequestParam String ipAddress, @RequestParam String reason) { return fraudService.blacklistIp(ipAddress, reason); }

    @PutMapping("/ip/{id}/remove")
    public BlacklistedIp removeBlacklist(@PathVariable Long id) { return fraudService.removeBlacklist(id); }

    @GetMapping("/ip/blacklisted")
    public List<BlacklistedIp> getAllBlacklisted() { return fraudService.getAllBlacklisted(); }
}
