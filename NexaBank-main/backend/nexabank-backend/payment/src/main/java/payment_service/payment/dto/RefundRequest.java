package payment_service.payment.dto;

import lombok.Data;

@Data
public class RefundRequest {
    private String reason;
}
