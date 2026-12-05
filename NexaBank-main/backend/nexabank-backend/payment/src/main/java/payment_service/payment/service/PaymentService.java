package payment_service.payment.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import payment_service.payment.dto.PaymentRequest;
import payment_service.payment.entity.Payment;
import payment_service.payment.repository.PaymentRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public Payment initiatePayment(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setUserId(request.getUserId());
        payment.setFromAccountId(request.getFromAccountId());
        payment.setToAccountId(request.getToAccountId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMode(request.getPaymentMode().toUpperCase());
        payment.setPaymentType(request.getPaymentType().toUpperCase());
        payment.setUpiId(request.getUpiId());
        payment.setDescription(request.getDescription());
        payment.setReferenceNumber(generateReferenceNumber());
        payment.setStatus("PENDING");
        payment.setInitiatedAt(LocalDateTime.now());
        payment = paymentRepository.save(payment);

        // Simulate payment processing
        return processPayment(payment);
    }

    private Payment processPayment(Payment payment) {
        try {
            // Simulate payment gateway processing
            boolean success = simulateGateway(payment.getPaymentMode(), payment.getAmount());
            if (success) {
                payment.setStatus("SUCCESS");
                payment.setCompletedAt(LocalDateTime.now());
            } else {
                payment.setStatus("FAILED");
                payment.setFailureReason("Payment declined by gateway");
            }
        } catch (Exception e) {
            payment.setStatus("FAILED");
            payment.setFailureReason(e.getMessage());
        }
        return paymentRepository.save(payment);
    }

    public Payment refundPayment(Long paymentId, String reason) {
        Payment payment = getById(paymentId);
        if (!payment.getStatus().equals("SUCCESS")) {
            throw new RuntimeException("Only successful payments can be refunded");
        }
        payment.setStatus("REFUNDED");
        payment.setFailureReason("Refund reason: " + reason);
        payment.setCompletedAt(LocalDateTime.now());
        return paymentRepository.save(payment);
    }

    public Payment checkStatus(Long paymentId) {
        return getById(paymentId);
    }

    public List<Payment> getByUser(Long userId) {
        return paymentRepository.findByUserId(userId);
    }

    public List<Payment> getByAccount(Long accountId) {
        return paymentRepository.findByFromAccountId(accountId);
    }

    public List<Payment> getByStatus(String status) {
        return paymentRepository.findByStatus(status);
    }

    public List<Payment> getByMode(String mode) {
        return paymentRepository.findByPaymentMode(mode);
    }

    public List<Payment> getByReference(String referenceNumber) {
        return paymentRepository.findByReferenceNumber(referenceNumber);
    }

    public List<Payment> getAll() {
        return paymentRepository.findAll();
    }

    public Payment getById(Long id) {
        return paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    private String generateReferenceNumber() {
        return "PAY" + UUID.randomUUID().toString().replace("-", "").substring(0, 12).toUpperCase();
    }

    private boolean simulateGateway(String mode, Double amount) {
        // Simulate: amounts over 999999 fail
        if (amount > 999999) return false;
        System.out.println("[GATEWAY] Processing " + mode + " payment of Rs." + amount);
        return true;
    }
}
