package payment_service.payment.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import payment_service.payment.dto.PaymentRequest;
import payment_service.payment.dto.RefundRequest;
import payment_service.payment.entity.Payment;
import payment_service.payment.service.PaymentService;

import java.util.List;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/initiate")
    public Payment initiatePayment(@RequestBody PaymentRequest request) {
        return paymentService.initiatePayment(request);
    }

    @PostMapping("/{id}/refund")
    public Payment refundPayment(@PathVariable Long id, @RequestBody RefundRequest request) {
        return paymentService.refundPayment(id, request.getReason());
    }

    @GetMapping("/{id}/status")
    public Payment checkStatus(@PathVariable Long id) {
        return paymentService.checkStatus(id);
    }

    @GetMapping("/{id}")
    public Payment getById(@PathVariable Long id) {
        return paymentService.getById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Payment> getByUser(@PathVariable Long userId) {
        return paymentService.getByUser(userId);
    }

    @GetMapping("/account/{accountId}")
    public List<Payment> getByAccount(@PathVariable Long accountId) {
        return paymentService.getByAccount(accountId);
    }

    @GetMapping("/status/{status}")
    public List<Payment> getByStatus(@PathVariable String status) {
        return paymentService.getByStatus(status);
    }

    @GetMapping("/mode/{mode}")
    public List<Payment> getByMode(@PathVariable String mode) {
        return paymentService.getByMode(mode);
    }

    @GetMapping("/reference/{ref}")
    public List<Payment> getByReference(@PathVariable String ref) {
        return paymentService.getByReference(ref);
    }

    @GetMapping
    public List<Payment> getAll() {
        return paymentService.getAll();
    }
}
