package otp_service.otp.dto;
import lombok.Data;

@Data
public class OtpVerifyRequest {
    private Long userId;
    private String otp;
    private String purpose;
}
