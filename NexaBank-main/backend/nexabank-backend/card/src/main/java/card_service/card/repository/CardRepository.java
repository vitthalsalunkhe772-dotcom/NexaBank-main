package card_service.card.repository;

import card_service.card.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findByUserId(Long userId);
    List<Card> findByAccountId(Long accountId);
    Optional<Card> findByCardNumber(String cardNumber);
    List<Card> findByStatus(String status);
    List<Card> findByCardType(String cardType);
}
