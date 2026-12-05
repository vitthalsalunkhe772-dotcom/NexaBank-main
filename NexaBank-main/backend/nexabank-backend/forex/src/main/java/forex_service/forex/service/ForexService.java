package forex_service.forex.service;
import forex_service.forex.dto.ExchangeRateRequest;
import forex_service.forex.dto.ForexTransactionRequest;
import forex_service.forex.entity.ExchangeRate;
import forex_service.forex.entity.ForexTransaction;
import forex_service.forex.repository.ExchangeRateRepository;
import forex_service.forex.repository.ForexTransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service @RequiredArgsConstructor
public class ForexService {
    private final ExchangeRateRepository exchangeRateRepository;
    private final ForexTransactionRepository forexTransactionRepository;

    public ExchangeRate updateRate(ExchangeRateRequest request) {
        ExchangeRate rate = new ExchangeRate();
        rate.setFromCurrency(request.getFromCurrency().toUpperCase());
        rate.setToCurrency(request.getToCurrency().toUpperCase());
        rate.setRate(request.getRate());
        rate.setBuyRate(request.getBuyRate());
        rate.setSellRate(request.getSellRate());
        rate.setEffectiveAt(LocalDateTime.now());
        rate.setUpdatedAt(LocalDateTime.now());
        return exchangeRateRepository.save(rate);
    }

    public ExchangeRate getRate(String from, String to) {
        return exchangeRateRepository
            .findTopByFromCurrencyAndToCurrencyOrderByUpdatedAtDesc(from.toUpperCase(), to.toUpperCase())
            .orElseThrow(() -> new RuntimeException("Exchange rate not found for " + from + " to " + to));
    }

    public String convertAmount(String from, String to, Double amount) {
        ExchangeRate rate = getRate(from, to);
        double converted = Math.round(amount * rate.getRate() * 100.0) / 100.0;
        return amount + " " + from.toUpperCase() + " = " + converted + " " + to.toUpperCase() + " (Rate: " + rate.getRate() + ")";
    }

    public ForexTransaction executeConversion(ForexTransactionRequest request) {
        ExchangeRate rate = getRate(request.getFromCurrency(), request.getToCurrency());
        double toAmount = Math.round(request.getFromAmount() * rate.getSellRate() * 100.0) / 100.0;
        ForexTransaction tx = new ForexTransaction();
        tx.setUserId(request.getUserId());
        tx.setAccountId(request.getAccountId());
        tx.setFromCurrency(request.getFromCurrency().toUpperCase());
        tx.setToCurrency(request.getToCurrency().toUpperCase());
        tx.setFromAmount(request.getFromAmount());
        tx.setToAmount(toAmount);
        tx.setRateApplied(rate.getSellRate());
        tx.setTransactionRef("FX" + UUID.randomUUID().toString().replace("-","").substring(0,10).toUpperCase());
        tx.setStatus("SUCCESS");
        tx.setExecutedAt(LocalDateTime.now());
        return forexTransactionRepository.save(tx);
    }

    public List<ForexTransaction> getByUserId(Long userId) { return forexTransactionRepository.findByUserId(userId); }
    public List<ExchangeRate> getRatesByFromCurrency(String from) { return exchangeRateRepository.findByFromCurrency(from.toUpperCase()); }
    public List<ExchangeRate> getAllRates() { return exchangeRateRepository.findAll(); }
    public List<ForexTransaction> getAllTransactions() { return forexTransactionRepository.findAll(); }
}
