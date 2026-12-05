package otp_service.otp.controller;
import otp_service.otp.dto.OtpRequest;
import otp_service.otp.dto.OtpVerifyRequest;
import otp_service.otp.entity.OtpRecord;
import otp_service.otp.service.OtpService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/otp") @RequiredArgsConstructor
public class OtpController {
    private final OtpService otpService;

    @PostMapping("/generate")
    public OtpRecord generateOtp(@RequestBody OtpRequest request) { return otpService.generateOtp(request); }

    @PostMapping("/verify")
    public String verifyOtp(@RequestBody OtpVerifyRequest request) { return otpService.verifyOtp(request); }

    @GetMapping("/user/{userId}")
    public List<OtpRecord> getByUserId(@PathVariable Long userId) { return otpService.getByUserId(userId); }

    @GetMapping("/status/{status}")
    public List<OtpRecord> getByStatus(@PathVariable String status) { return otpService.getByStatus(status); }

    @GetMapping
    public List<OtpRecord> getAll() { return otpService.getAll(); }
}
