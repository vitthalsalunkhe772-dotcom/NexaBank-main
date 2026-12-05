package forex_service.forex.repository;
import forex_service.forex.entity.ExchangeRate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface ExchangeRateRepository extends JpaRepository<ExchangeRate, Long> {
    Optional<ExchangeRate> findTopByFromCurrencyAndToCurrencyOrderByUpdatedAtDesc(String from, String to);
    List<ExchangeRate> findByFromCurrency(String from);
}
