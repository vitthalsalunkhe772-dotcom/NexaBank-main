package card_service.card.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@Table(name = "cards")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long accountId;
    private String cardNumber;
    private String cardType;       // DEBIT, CREDIT
    private String cardNetwork;    // VISA, MASTERCARD, RUPAY
    private String cardHolderName;
    private String cvv;
    private LocalDate expiryDate;
    private Double creditLimit;    // only for CREDIT cards
    private Double usedLimit;      // only for CREDIT cards
    private String status;         // ACTIVE, BLOCKED, EXPIRED, CANCELLED
    private String pin;
    private LocalDateTime issuedAt;
    private LocalDateTime blockedAt;
}
