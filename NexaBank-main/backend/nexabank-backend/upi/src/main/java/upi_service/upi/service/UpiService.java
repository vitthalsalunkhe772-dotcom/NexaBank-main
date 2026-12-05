package upi_service.upi.service;
import upi_service.upi.dto.UpiTransactionRequest;
import upi_service.upi.dto.VpaRequest;
import upi_service.upi.entity.UpiTransaction;
import upi_service.upi.entity.VpaRecord;
import upi_service.upi.repository.UpiTransactionRepository;
import upi_service.upi.repository.VpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service @RequiredArgsConstructor
public class UpiService {
    private final UpiTransactionRepository upiTransactionRepository;
    private final VpaRepository vpaRepository;

    public VpaRecord registerVpa(VpaRequest request) {
        if (vpaRepository.existsByVpa(request.getVpa()))
            throw new RuntimeException("VPA already registered: " + request.getVpa());
        VpaRecord vpa = new VpaRecord();
        vpa.setUserId(request.getUserId());
        vpa.setAccountId(request.getAccountId());
        vpa.setVpa(request.getVpa().toLowerCase());
        vpa.setPrimary(request.isPrimary());
        vpa.setActive(true);
        vpa.setCreatedAt(LocalDateTime.now());
        return vpaRepository.save(vpa);
    }

    public String validateVpa(String vpa) {
        return vpaRepository.findByVpa(vpa.toLowerCase())
            .map(v -> "VALID: VPA belongs to userId " + v.getUserId())
            .orElse("INVALID: VPA not registered");
    }

    public UpiTransaction initiatePayment(UpiTransactionRequest request) {
        if (!vpaRepository.existsByVpa(request.getSenderVpa().toLowerCase()))
            throw new RuntimeException("Sender VPA not registered");
        UpiTransaction tx = new UpiTransaction();
        tx.setUserId(request.getUserId());
        tx.setSenderVpa(request.getSenderVpa().toLowerCase());
        tx.setReceiverVpa(request.getReceiverVpa().toLowerCase());
        tx.setAmount(request.getAmount());
        tx.setPaymentMode(request.getPaymentMode().toUpperCase());
        tx.setRemarks(request.getRemarks());
        tx.setTransactionRef("UTR" + UUID.randomUUID().toString().replace("-","").substring(0,12).toUpperCase());
        tx.setStatus("SUCCESS");
        tx.setInitiatedAt(LocalDateTime.now());
        tx.setCompletedAt(LocalDateTime.now());
        return upiTransactionRepository.save(tx);
    }

    public UpiTransaction getById(Long id) {
        return upiTransactionRepository.findById(id).orElseThrow(() -> new RuntimeException("Transaction not found"));
    }
    public List<UpiTransaction> getByUserId(Long userId) { return upiTransactionRepository.findByUserId(userId); }
    public List<UpiTransaction> getByStatus(String status) { return upiTransactionRepository.findByStatus(status.toUpperCase()); }
    public List<UpiTransaction> getByMode(String mode) { return upiTransactionRepository.findByPaymentMode(mode.toUpperCase()); }
    public List<UpiTransaction> getAll() { return upiTransactionRepository.findAll(); }
    public List<VpaRecord> getVpasByUser(Long userId) { return vpaRepository.findByUserId(userId); }
}
