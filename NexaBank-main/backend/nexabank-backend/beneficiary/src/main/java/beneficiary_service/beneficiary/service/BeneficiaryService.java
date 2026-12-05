package beneficiary_service.beneficiary.service;
import beneficiary_service.beneficiary.dto.BeneficiaryRequest;
import beneficiary_service.beneficiary.entity.Beneficiary;
import beneficiary_service.beneficiary.repository.BeneficiaryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service @RequiredArgsConstructor
public class BeneficiaryService {
    private final BeneficiaryRepository beneficiaryRepository;

    public Beneficiary addBeneficiary(BeneficiaryRequest request) {
        if (beneficiaryRepository.findByUserIdAndAccountNumber(request.getUserId(), request.getAccountNumber()).isPresent())
            throw new RuntimeException("Beneficiary already exists with this account number");
        Beneficiary b = new Beneficiary();
        b.setUserId(request.getUserId());
        b.setBeneficiaryName(request.getBeneficiaryName().toUpperCase());
        b.setAccountNumber(request.getAccountNumber());
        b.setIfscCode(request.getIfscCode() != null ? request.getIfscCode().toUpperCase() : null);
        b.setBankName(request.getBankName());
        b.setAccountType(request.getAccountType() != null ? request.getAccountType().toUpperCase() : null);
        b.setPaymentType(request.getPaymentType().toUpperCase());
        b.setUpiId(request.getUpiId());
        b.setNickname(request.getNickname());
        b.setStatus("PENDING");
        b.setAddedAt(LocalDateTime.now());
        return beneficiaryRepository.save(b);
    }

    public Beneficiary activateBeneficiary(Long id) {
        Beneficiary b = getById(id);
        b.setStatus("ACTIVE");
        b.setActivatedAt(LocalDateTime.now());
        return beneficiaryRepository.save(b);
    }

    public Beneficiary blockBeneficiary(Long id) {
        Beneficiary b = getById(id);
        b.setStatus("BLOCKED");
        b.setUpdatedAt(LocalDateTime.now());
        return beneficiaryRepository.save(b);
    }

    public Beneficiary deleteBeneficiary(Long id) {
        Beneficiary b = getById(id);
        b.setStatus("DELETED");
        b.setUpdatedAt(LocalDateTime.now());
        return beneficiaryRepository.save(b);
    }

    public Beneficiary getById(Long id) {
        return beneficiaryRepository.findById(id).orElseThrow(() -> new RuntimeException("Beneficiary not found"));
    }
    public List<Beneficiary> getByUserId(Long userId) { return beneficiaryRepository.findByUserId(userId); }
    public List<Beneficiary> getActiveByUserId(Long userId) { return beneficiaryRepository.findByUserIdAndStatus(userId, "ACTIVE"); }
    public List<Beneficiary> getAll() { return beneficiaryRepository.findAll(); }
}
