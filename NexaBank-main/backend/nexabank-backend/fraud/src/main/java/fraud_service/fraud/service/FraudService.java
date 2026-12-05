package fraud_service.fraud.service;
import fraud_service.fraud.dto.FraudAlertRequest;
import fraud_service.fraud.dto.ResolutionRequest;
import fraud_service.fraud.entity.BlacklistedIp;
import fraud_service.fraud.entity.FraudAlert;
import fraud_service.fraud.repository.BlacklistedIpRepository;
import fraud_service.fraud.repository.FraudAlertRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service @RequiredArgsConstructor
public class FraudService {
    private final FraudAlertRepository fraudAlertRepository;
    private final BlacklistedIpRepository blacklistedIpRepository;

    public FraudAlert raiseAlert(FraudAlertRequest request) {
        FraudAlert alert = new FraudAlert();
        alert.setUserId(request.getUserId());
        alert.setAccountId(request.getAccountId());
        alert.setTransactionId(request.getTransactionId());
        alert.setAlertType(request.getAlertType().toUpperCase());
        alert.setSeverity(request.getSeverity().toUpperCase());
        alert.setDescription(request.getDescription());
        alert.setIpAddress(request.getIpAddress());
        alert.setTransactionAmount(request.getTransactionAmount());
        alert.setStatus("OPEN");
        alert.setDetectedAt(LocalDateTime.now());
        return fraudAlertRepository.save(alert);
    }

    public FraudAlert resolveAlert(Long id, ResolutionRequest request) {
        FraudAlert alert = getById(id);
        alert.setStatus(request.getStatus().toUpperCase());
        alert.setResolvedBy(request.getResolvedBy());
        alert.setResolutionNote(request.getResolutionNote());
        alert.setResolvedAt(LocalDateTime.now());
        return fraudAlertRepository.save(alert);
    }

    public String checkIp(String ipAddress) {
        return blacklistedIpRepository.findByIpAddressAndActiveTrue(ipAddress)
            .map(ip -> "BLACKLISTED: " + ip.getReason())
            .orElse("CLEAN");
    }

    public BlacklistedIp blacklistIp(String ipAddress, String reason) {
        BlacklistedIp ip = new BlacklistedIp();
        ip.setIpAddress(ipAddress);
        ip.setReason(reason);
        ip.setBlacklistedAt(LocalDateTime.now());
        ip.setActive(true);
        return blacklistedIpRepository.save(ip);
    }

    public BlacklistedIp removeBlacklist(Long id) {
        BlacklistedIp ip = blacklistedIpRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Blacklisted IP not found"));
        ip.setActive(false);
        return blacklistedIpRepository.save(ip);
    }

    public FraudAlert getById(Long id) {
        return fraudAlertRepository.findById(id).orElseThrow(() -> new RuntimeException("Alert not found"));
    }
    public List<FraudAlert> getByUserId(Long userId) { return fraudAlertRepository.findByUserId(userId); }
    public List<FraudAlert> getBySeverity(String severity) { return fraudAlertRepository.findBySeverity(severity.toUpperCase()); }
    public List<FraudAlert> getByStatus(String status) { return fraudAlertRepository.findByStatus(status.toUpperCase()); }
    public List<FraudAlert> getByAlertType(String type) { return fraudAlertRepository.findByAlertType(type.toUpperCase()); }
    public List<FraudAlert> getAllAlerts() { return fraudAlertRepository.findAll(); }
    public List<BlacklistedIp> getAllBlacklisted() { return blacklistedIpRepository.findByActiveTrue(); }
}
