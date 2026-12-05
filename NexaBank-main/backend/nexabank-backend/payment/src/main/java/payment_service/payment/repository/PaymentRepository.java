package payment_service.payment.repository;

import payment_service.payment.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByUserId(Long userId);
    List<Payment> findByFromAccountId(Long accountId);
    List<Payment> findByStatus(String status);
    List<Payment> findByPaymentMode(String paymentMode);
    List<Payment> findByReferenceNumber(String referenceNumber);
}
