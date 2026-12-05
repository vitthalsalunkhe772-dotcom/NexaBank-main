package payment_service.payment.dto;

import lombok.Data;

@Data
public class PaymentRequest {
    private Long userId;
    private Long fromAccountId;
    private Long toAccountId;
    private Double amount;
    private String paymentMode;
    private String paymentType;
    private String upiId;
    private String description;
}
