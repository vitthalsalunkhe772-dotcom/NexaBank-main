package transaction_service.transaction.client;

import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AccountClient {

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE = "http://account:8081";

    public Double getBalance(Long accountId, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        ResponseEntity<AccountResponse> resp = restTemplate.exchange(
                BASE + "/accounts/" + accountId,
                HttpMethod.GET, entity, AccountResponse.class);
        return resp.getBody() != null ? resp.getBody().getBalance() : null;
    }

    public void updateBalance(Long accountId, Double newBalance, String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        HttpEntity<Void> entity = new HttpEntity<>(headers);
        restTemplate.exchange(
                BASE + "/accounts/" + accountId + "/balance?amount=" + newBalance,
                HttpMethod.PUT, entity, String.class);
    }

    static class AccountResponse {
        private Double balance;
        public Double getBalance() { return balance; }
        public void setBalance(Double balance) { this.balance = balance; }
    }
}
