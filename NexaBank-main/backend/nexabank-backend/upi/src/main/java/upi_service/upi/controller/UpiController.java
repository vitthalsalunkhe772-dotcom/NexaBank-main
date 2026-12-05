package upi_service.upi.controller;
import upi_service.upi.dto.UpiTransactionRequest;
import upi_service.upi.dto.VpaRequest;
import upi_service.upi.entity.UpiTransaction;
import upi_service.upi.entity.VpaRecord;
import upi_service.upi.service.UpiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/upi") @RequiredArgsConstructor
public class UpiController {
    private final UpiService upiService;

    @PostMapping("/vpa/register")
    public VpaRecord registerVpa(@RequestBody VpaRequest request) { return upiService.registerVpa(request); }

    @GetMapping("/vpa/validate")
    public String validateVpa(@RequestParam String vpa) { return upiService.validateVpa(vpa); }

    @GetMapping("/vpa/user/{userId}")
    public List<VpaRecord> getVpasByUser(@PathVariable Long userId) { return upiService.getVpasByUser(userId); }

    @PostMapping("/pay")
    public UpiTransaction initiatePayment(@RequestBody UpiTransactionRequest request) { return upiService.initiatePayment(request); }

    @GetMapping("/{id}")
    public UpiTransaction getById(@PathVariable Long id) { return upiService.getById(id); }

    @GetMapping("/user/{userId}")
    public List<UpiTransaction> getByUserId(@PathVariable Long userId) { return upiService.getByUserId(userId); }

    @GetMapping("/status/{status}")
    public List<UpiTransaction> getByStatus(@PathVariable String status) { return upiService.getByStatus(status); }

    @GetMapping("/mode/{mode}")
    public List<UpiTransaction> getByMode(@PathVariable String mode) { return upiService.getByMode(mode); }

    @GetMapping
    public List<UpiTransaction> getAll() { return upiService.getAll(); }
}
