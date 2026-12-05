package beneficiary_service.beneficiary.dto;
import lombok.Data;

@Data
public class BeneficiaryRequest {
    private Long userId;
    private String beneficiaryName;
    private String accountNumber;
    private String ifscCode;
    private String bankName;
    private String accountType;
    private String paymentType;
    private String upiId;
    private String nickname;
}
