package card_service.card.service;

import card_service.card.dto.CardRequest;
import card_service.card.entity.Card;
import card_service.card.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class CardService {

    private final CardRepository cardRepository;

    public Card issueCard(CardRequest request) {
        Card card = new Card();
        card.setUserId(request.getUserId());
        card.setAccountId(request.getAccountId());
        card.setCardNumber(generateCardNumber());
        card.setCardType(request.getCardType().toUpperCase());
        card.setCardNetwork(request.getCardNetwork().toUpperCase());
        card.setCardHolderName(request.getCardHolderName().toUpperCase());
        card.setCvv(generateCvv());
        card.setExpiryDate(LocalDate.now().plusYears(5));
        card.setStatus("ACTIVE");
        card.setIssuedAt(LocalDateTime.now());

        if (request.getCardType().equalsIgnoreCase("CREDIT")) {
            card.setCreditLimit(request.getCreditLimit() != null ? request.getCreditLimit() : 100000.0);
            card.setUsedLimit(0.0);
        } else {
            card.setCreditLimit(0.0);
            card.setUsedLimit(0.0);
        }

        return cardRepository.save(card);
    }

    public Card blockCard(Long cardId) {
        Card card = getCardById(cardId);
        if (card.getStatus().equals("BLOCKED")) throw new RuntimeException("Card is already blocked");
        card.setStatus("BLOCKED");
        card.setBlockedAt(LocalDateTime.now());
        return cardRepository.save(card);
    }

    public Card unblockCard(Long cardId) {
        Card card = getCardById(cardId);
        if (!card.getStatus().equals("BLOCKED")) throw new RuntimeException("Card is not blocked");
        card.setStatus("ACTIVE");
        card.setBlockedAt(null);
        return cardRepository.save(card);
    }

    public Card cancelCard(Long cardId) {
        Card card = getCardById(cardId);
        if (card.getStatus().equals("CANCELLED")) throw new RuntimeException("Card is already cancelled");
        card.setStatus("CANCELLED");
        return cardRepository.save(card);
    }

    public Card setPin(Long cardId, String pin) {
        if (pin.length() != 4) throw new RuntimeException("PIN must be 4 digits");
        Card card = getCardById(cardId);
        card.setPin(pin);
        return cardRepository.save(card);
    }

    public String checkBalance(Long cardId) {
        Card card = getCardById(cardId);
        if (!card.getCardType().equals("CREDIT")) return "Balance check is only for CREDIT cards";
        double available = card.getCreditLimit() - card.getUsedLimit();
        return "Credit Limit: " + card.getCreditLimit() + " | Used: " + card.getUsedLimit() + " | Available: " + available;
    }

    public Card getCardById(Long cardId) {
        return cardRepository.findById(cardId).orElseThrow(() -> new RuntimeException("Card not found"));
    }

    public List<Card> getCardsByUser(Long userId) {
        return cardRepository.findByUserId(userId);
    }

    public List<Card> getCardsByAccount(Long accountId) {
        return cardRepository.findByAccountId(accountId);
    }

    public List<Card> getCardsByStatus(String status) {
        return cardRepository.findByStatus(status);
    }

    public List<Card> getAllCards() {
        return cardRepository.findAll();
    }

    private String generateCardNumber() {
        Random random = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            if (i > 0 && i % 4 == 0) sb.append("-");
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    private String generateCvv() {
        return String.format("%03d", new Random().nextInt(1000));
    }
}
