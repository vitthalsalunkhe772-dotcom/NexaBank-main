package otp_service.otp.repository;
import otp_service.otp.entity.OtpRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface OtpRepository extends JpaRepository<OtpRecord, Long> {
    Optional<OtpRecord> findTopByUserIdAndPurposeAndStatusOrderByCreatedAtDesc(Long userId, String purpose, String status);
    List<OtpRecord> findByUserId(Long userId);
    List<OtpRecord> findByStatus(String status);
}
