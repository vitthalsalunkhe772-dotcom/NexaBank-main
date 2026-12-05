package upi_service.upi.dto;
import lombok.Data;

@Data
public class UpiTransactionRequest {
    private Long userId;
    private String senderVpa;
    private String receiverVpa;
    private Double amount;
    private String paymentMode;
    private String remarks;
}
