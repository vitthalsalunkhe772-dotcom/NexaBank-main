package forex_service.forex.controller;
import forex_service.forex.dto.ExchangeRateRequest;
import forex_service.forex.dto.ForexTransactionRequest;
import forex_service.forex.entity.ExchangeRate;
import forex_service.forex.entity.ForexTransaction;
import forex_service.forex.service.ForexService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/forex") @RequiredArgsConstructor
public class ForexController {
    private final ForexService forexService;

    @PostMapping("/rates")
    public ExchangeRate updateRate(@RequestBody ExchangeRateRequest request) { return forexService.updateRate(request); }

    @GetMapping("/rates")
    public List<ExchangeRate> getAllRates() { return forexService.getAllRates(); }

    @GetMapping("/rates/{from}/{to}")
    public ExchangeRate getRate(@PathVariable String from, @PathVariable String to) { return forexService.getRate(from, to); }

    @GetMapping("/rates/{from}")
    public List<ExchangeRate> getRatesByFrom(@PathVariable String from) { return forexService.getRatesByFromCurrency(from); }

    @GetMapping("/convert")
    public String convert(@RequestParam String from, @RequestParam String to, @RequestParam Double amount) { return forexService.convertAmount(from, to, amount); }

    @PostMapping("/execute")
    public ForexTransaction executeConversion(@RequestBody ForexTransactionRequest request) { return forexService.executeConversion(request); }

    @GetMapping("/user/{userId}")
    public List<ForexTransaction> getByUserId(@PathVariable Long userId) { return forexService.getByUserId(userId); }

    @GetMapping("/transactions")
    public List<ForexTransaction> getAllTransactions() { return forexService.getAllTransactions(); }
}
