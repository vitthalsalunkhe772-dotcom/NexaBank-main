package kyc_service.kyc.service;

import kyc_service.kyc.dto.KycRequest;
import kyc_service.kyc.entity.KycRecord;
import kyc_service.kyc.repository.KycRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class KycService {

    private final KycRepository kycRepository;

    public KycRecord submitKyc(KycRequest request) {
        if (kycRepository.existsByUserId(request.getUserId())) {
            throw new RuntimeException("KYC already submitted for userId: " + request.getUserId());
        }
        KycRecord record = new KycRecord();
        record.setUserId(request.getUserId());
        record.setFullName(request.getFullName().toUpperCase());
        record.setEmail(request.getEmail());
        record.setPhone(request.getPhone());
        record.setDateOfBirth(request.getDateOfBirth());
        record.setGender(request.getGender().toUpperCase());
        record.setNationality(request.getNationality().toUpperCase());
        record.setDocumentType(request.getDocumentType().toUpperCase());
        record.setDocumentNumber(request.getDocumentNumber().toUpperCase());
        record.setDocumentExpiry(request.getDocumentExpiry());
        record.setAddressLine1(request.getAddressLine1());
        record.setAddressLine2(request.getAddressLine2());
        record.setCity(request.getCity());
        record.setState(request.getState());
        record.setPinCode(request.getPinCode());
        record.setCountry(request.getCountry());
        record.setStatus("PENDING");
        record.setSubmittedAt(LocalDateTime.now());
        return kycRepository.save(record);
    }

    public KycRecord verifyKyc(Long id) {
        KycRecord record = getById(id);
        if (record.getStatus().equals("VERIFIED")) throw new RuntimeException("KYC is already verified");
        record.setStatus("VERIFIED");
        record.setRejectionReason(null);
        record.setVerifiedAt(LocalDateTime.now());
        record.setUpdatedAt(LocalDateTime.now());
        return kycRepository.save(record);
    }

    public KycRecord rejectKyc(Long id, String reason) {
        KycRecord record = getById(id);
        if (record.getStatus().equals("REJECTED")) throw new RuntimeException("KYC is already rejected");
        record.setStatus("REJECTED");
        record.setRejectionReason(reason);
        record.setUpdatedAt(LocalDateTime.now());
        return kycRepository.save(record);
    }

    public KycRecord updateKyc(Long id, KycRequest request) {
        KycRecord record = getById(id);
        record.setFullName(request.getFullName().toUpperCase());
        record.setEmail(request.getEmail());
        record.setPhone(request.getPhone());
        record.setDateOfBirth(request.getDateOfBirth());
        record.setGender(request.getGender().toUpperCase());
        record.setNationality(request.getNationality().toUpperCase());
        record.setDocumentType(request.getDocumentType().toUpperCase());
        record.setDocumentNumber(request.getDocumentNumber().toUpperCase());
        record.setDocumentExpiry(request.getDocumentExpiry());
        record.setAddressLine1(request.getAddressLine1());
        record.setAddressLine2(request.getAddressLine2());
        record.setCity(request.getCity());
        record.setState(request.getState());
        record.setPinCode(request.getPinCode());
        record.setCountry(request.getCountry());
        record.setStatus("PENDING");
        record.setUpdatedAt(LocalDateTime.now());
        return kycRepository.save(record);
    }

    public KycRecord getById(Long id) {
        return kycRepository.findById(id).orElseThrow(() -> new RuntimeException("KYC record not found"));
    }

    public KycRecord getByUserId(Long userId) {
        return kycRepository.findByUserId(userId).orElseThrow(() -> new RuntimeException("KYC not found for userId: " + userId));
    }

    public List<KycRecord> getByStatus(String status) {
        return kycRepository.findByStatus(status);
    }

    public List<KycRecord> getAllKyc() {
        return kycRepository.findAll();
    }
}
