package card_service.card.controller;

import card_service.card.dto.CardRequest;
import card_service.card.dto.PinRequest;
import card_service.card.entity.Card;
import card_service.card.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cards")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @PostMapping("/issue")
    public Card issueCard(@RequestBody CardRequest request) {
        return cardService.issueCard(request);
    }

    @PutMapping("/{id}/block")
    public Card blockCard(@PathVariable Long id) {
        return cardService.blockCard(id);
    }

    @PutMapping("/{id}/unblock")
    public Card unblockCard(@PathVariable Long id) {
        return cardService.unblockCard(id);
    }

    @PutMapping("/{id}/cancel")
    public Card cancelCard(@PathVariable Long id) {
        return cardService.cancelCard(id);
    }

    @PutMapping("/{id}/pin")
    public Card setPin(@PathVariable Long id, @RequestBody PinRequest request) {
        return cardService.setPin(id, request.getPin());
    }

    @GetMapping("/{id}/balance")
    public String checkBalance(@PathVariable Long id) {
        return cardService.checkBalance(id);
    }

    @GetMapping("/{id}")
    public Card getCard(@PathVariable Long id) {
        return cardService.getCardById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Card> getCardsByUser(@PathVariable Long userId) {
        return cardService.getCardsByUser(userId);
    }

    @GetMapping("/account/{accountId}")
    public List<Card> getCardsByAccount(@PathVariable Long accountId) {
        return cardService.getCardsByAccount(accountId);
    }

    @GetMapping("/status/{status}")
    public List<Card> getCardsByStatus(@PathVariable String status) {
        return cardService.getCardsByStatus(status);
    }

    @GetMapping
    public List<Card> getAllCards() {
        return cardService.getAllCards();
    }
}
