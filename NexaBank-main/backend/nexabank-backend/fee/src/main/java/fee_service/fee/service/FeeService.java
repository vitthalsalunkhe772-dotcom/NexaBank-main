package fee_service.fee.service;
import fee_service.fee.dto.FeeChargeRequest;
import fee_service.fee.dto.FeeConfigRequest;
import fee_service.fee.entity.FeeConfig;
import fee_service.fee.entity.FeeTransaction;
import fee_service.fee.repository.FeeConfigRepository;
import fee_service.fee.repository.FeeTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service @RequiredArgsConstructor
public class FeeService {
    private final FeeConfigRepository feeConfigRepository;
    private final FeeTransactionRepository feeTransactionRepository;

    public FeeConfig createFeeConfig(FeeConfigRequest request) {
        FeeConfig config = new FeeConfig();
        config.setFeeType(request.getFeeType().toUpperCase());
        config.setApplicableTo(request.getApplicableTo().toUpperCase());
        config.setFeeAmount(request.getFeeAmount());
        config.setFeePercentage(request.getFeePercentage());
        config.setPercentage(request.isPercentage());
        config.setMinFee(request.getMinFee());
        config.setMaxFee(request.getMaxFee());
        config.setStatus("ACTIVE");
        config.setCreatedAt(LocalDateTime.now());
        return feeConfigRepository.save(config);
    }

    public FeeConfig deactivateConfig(Long id) {
        FeeConfig config = getConfigById(id);
        config.setStatus("INACTIVE");
        config.setUpdatedAt(LocalDateTime.now());
        return feeConfigRepository.save(config);
    }

    public FeeTransaction chargeFee(FeeChargeRequest request) {
        FeeConfig config = getConfigById(request.getFeeConfigId());
        double feeCharged;
        if (config.isPercentage()) {
            feeCharged = request.getBaseAmount() * config.getFeePercentage() / 100;
            if (config.getMinFee() != null) feeCharged = Math.max(feeCharged, config.getMinFee());
            if (config.getMaxFee() != null) feeCharged = Math.min(feeCharged, config.getMaxFee());
        } else {
            feeCharged = config.getFeeAmount();
        }
        FeeTransaction tx = new FeeTransaction();
        tx.setUserId(request.getUserId());
        tx.setAccountId(request.getAccountId());
        tx.setFeeConfigId(request.getFeeConfigId());
        tx.setFeeType(config.getFeeType());
        tx.setBaseAmount(request.getBaseAmount());
        tx.setFeeCharged(Math.round(feeCharged * 100.0) / 100.0);
        tx.setStatus("CHARGED");
        tx.setChargedAt(LocalDateTime.now());
        return feeTransactionRepository.save(tx);
    }

    public FeeTransaction waiveFee(Long id, String reason) {
        FeeTransaction tx = feeTransactionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Fee transaction not found"));
        tx.setStatus("WAIVED");
        tx.setWaiverReason(reason);
        return feeTransactionRepository.save(tx);
    }

    public FeeConfig getConfigById(Long id) { return feeConfigRepository.findById(id).orElseThrow(() -> new RuntimeException("Fee config not found")); }
    public List<FeeConfig> getConfigByType(String type) { return feeConfigRepository.findByFeeType(type.toUpperCase()); }
    public List<FeeConfig> getActiveConfigs() { return feeConfigRepository.findByStatus("ACTIVE"); }
    public List<FeeTransaction> getFeesByUserId(Long userId) { return feeTransactionRepository.findByUserId(userId); }
    public List<FeeTransaction> getFeesByAccountId(Long accountId) { return feeTransactionRepository.findByAccountId(accountId); }
    public List<FeeTransaction> getAllFees() { return feeTransactionRepository.findAll(); }
}
