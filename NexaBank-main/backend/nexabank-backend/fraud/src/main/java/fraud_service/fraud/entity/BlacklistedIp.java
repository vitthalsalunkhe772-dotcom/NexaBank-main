package fraud_service.fraud.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="blacklisted_ips")
public class BlacklistedIp {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String ipAddress;
    private String reason;
    private LocalDateTime blacklistedAt;
    private boolean active;
}
