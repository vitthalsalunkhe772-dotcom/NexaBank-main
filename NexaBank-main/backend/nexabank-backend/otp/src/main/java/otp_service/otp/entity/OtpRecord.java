package otp_service.otp.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity @Data @Table(name="otp_records")
public class OtpRecord {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private Long userId;
    private String email;
    private String phone;
    private String otp;
    private String purpose;       // LOGIN, TRANSACTION, PASSWORD_RESET, REGISTRATION
    private String status;        // PENDING, VERIFIED, EXPIRED
    private int attempts;
    private LocalDateTime createdAt;
    private LocalDateTime expiresAt;
    private LocalDateTime verifiedAt;
}
