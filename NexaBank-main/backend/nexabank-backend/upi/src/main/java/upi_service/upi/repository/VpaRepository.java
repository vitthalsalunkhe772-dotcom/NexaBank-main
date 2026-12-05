package upi_service.upi.repository;
import upi_service.upi.entity.VpaRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface VpaRepository extends JpaRepository<VpaRecord, Long> {
    Optional<VpaRecord> findByVpa(String vpa);
    List<VpaRecord> findByUserId(Long userId);
    boolean existsByVpa(String vpa);
}
