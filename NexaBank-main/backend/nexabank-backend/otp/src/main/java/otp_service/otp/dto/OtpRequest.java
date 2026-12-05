package otp_service.otp.dto;
import lombok.Data;

@Data
public class OtpRequest {
    private Long userId;
    private String email;
    private String phone;
    private String purpose;
}
