package kyc_service.kyc.controller;

import kyc_service.kyc.dto.KycRequest;
import kyc_service.kyc.dto.RejectionRequest;
import kyc_service.kyc.entity.KycRecord;
import kyc_service.kyc.service.KycService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/kyc")
@RequiredArgsConstructor
public class KycController {

    private final KycService kycService;

    @PostMapping("/submit")
    public KycRecord submitKyc(@RequestBody KycRequest request) {
        return kycService.submitKyc(request);
    }

    @PutMapping("/{id}/verify")
    public KycRecord verifyKyc(@PathVariable Long id) {
        return kycService.verifyKyc(id);
    }

    @PutMapping("/{id}/reject")
    public KycRecord rejectKyc(@PathVariable Long id, @RequestBody RejectionRequest request) {
        return kycService.rejectKyc(id, request.getReason());
    }

    @PutMapping("/{id}/update")
    public KycRecord updateKyc(@PathVariable Long id, @RequestBody KycRequest request) {
        return kycService.updateKyc(id, request);
    }

    @GetMapping("/{id}")
    public KycRecord getById(@PathVariable Long id) {
        return kycService.getById(id);
    }

    @GetMapping("/user/{userId}")
    public KycRecord getByUserId(@PathVariable Long userId) {
        return kycService.getByUserId(userId);
    }

    @GetMapping("/status/{status}")
    public List<KycRecord> getByStatus(@PathVariable String status) {
        return kycService.getByStatus(status);
    }

    @GetMapping
    public List<KycRecord> getAllKyc() {
        return kycService.getAllKyc();
    }
}
