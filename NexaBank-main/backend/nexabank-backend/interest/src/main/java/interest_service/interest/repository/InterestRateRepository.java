package interest_service.interest.repository;

import interest_service.interest.entity.InterestRate;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InterestRateRepository extends JpaRepository<InterestRate, Long> {
    List<InterestRate> findByProductType(String productType);
    List<InterestRate> findByStatus(String status);
    List<InterestRate> findByProductTypeAndStatus(String productType, String status);
    List<InterestRate> findByRateCategory(String rateCategory);
}
