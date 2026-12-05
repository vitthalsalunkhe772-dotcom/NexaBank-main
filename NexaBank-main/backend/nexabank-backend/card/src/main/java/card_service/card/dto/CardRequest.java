package card_service.card.dto;

import lombok.Data;

@Data
public class CardRequest {
    private Long userId;
    private Long accountId;
    private String cardType;
    private String cardNetwork;
    private String cardHolderName;
    private Double creditLimit;
}
