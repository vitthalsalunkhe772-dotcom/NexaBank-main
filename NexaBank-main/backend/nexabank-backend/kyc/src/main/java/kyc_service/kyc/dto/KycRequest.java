package kyc_service.kyc.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class KycRequest {
    private Long userId;
    private String fullName;
    private String email;
    private String phone;
    private String dateOfBirth;
    private String gender;
    private String nationality;
    private String documentType;
    private String documentNumber;
    private LocalDate documentExpiry;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String pinCode;
    private String country;
}
