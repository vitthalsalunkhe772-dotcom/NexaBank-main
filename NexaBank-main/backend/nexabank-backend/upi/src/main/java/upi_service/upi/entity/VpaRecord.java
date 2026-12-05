package upi_service.upi.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="vpa_records")
public class VpaRecord {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private Long accountId;
    private String vpa;             // e.g. user@bankname
    private boolean isPrimary;
    private boolean active;
    private LocalDateTime createdAt;
}
