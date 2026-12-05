package fraud_service.fraud.repository;
import fraud_service.fraud.entity.BlacklistedIp;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface BlacklistedIpRepository extends JpaRepository<BlacklistedIp, Long> {
    Optional<BlacklistedIp> findByIpAddressAndActiveTrue(String ipAddress);
    List<BlacklistedIp> findByActiveTrue();
}
