package kyc_service.kyc.repository;

import kyc_service.kyc.entity.KycRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface KycRepository extends JpaRepository<KycRecord, Long> {
    Optional<KycRecord> findByUserId(Long userId);
    Optional<KycRecord> findByDocumentNumber(String documentNumber);
    List<KycRecord> findByStatus(String status);
    boolean existsByUserId(Long userId);
}
