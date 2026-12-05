package otp_service.otp.service;

import otp_service.otp.dto.OtpRequest;
import otp_service.otp.dto.OtpVerifyRequest;
import otp_service.otp.entity.OtpRecord;
import otp_service.otp.repository.OtpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final OtpRepository otpRepository;
    private final StringRedisTemplate redisTemplate;

    private String redisKey(Long userId, String purpose) {
        return "otp:" + userId + ":" + purpose.toUpperCase();
    }

    public OtpRecord generateOtp(OtpRequest request) {
        // Expire existing pending OTPs
        otpRepository.findTopByUserIdAndPurposeAndStatusOrderByCreatedAtDesc(
            request.getUserId(), request.getPurpose().toUpperCase(), "PENDING")
            .ifPresent(old -> { old.setStatus("EXPIRED"); otpRepository.save(old); });

        String code = generateCode();

        // Store in Redis with 5-minute TTL
        redisTemplate.opsForValue().set(
            redisKey(request.getUserId(), request.getPurpose()),
            code, 5, TimeUnit.MINUTES
        );

        // Also persist in DB for audit trail
        OtpRecord record = new OtpRecord();
        record.setUserId(request.getUserId());
        record.setEmail(request.getEmail());
        record.setPhone(request.getPhone());
        record.setOtp(code);
        record.setPurpose(request.getPurpose().toUpperCase());
        record.setStatus("PENDING");
        record.setAttempts(0);
        record.setCreatedAt(LocalDateTime.now());
        record.setExpiresAt(LocalDateTime.now().plusMinutes(5));
        return otpRepository.save(record);
    }

    public String verifyOtp(OtpVerifyRequest request) {
        String key = redisKey(request.getUserId(), request.getPurpose());

        // First check Redis (fast path)
        String cachedOtp = redisTemplate.opsForValue().get(key);
        if (cachedOtp != null) {
            if (cachedOtp.equals(request.getOtp())) {
                redisTemplate.delete(key); // One-time use
                // Update DB record
                otpRepository.findTopByUserIdAndPurposeAndStatusOrderByCreatedAtDesc(
                    request.getUserId(), request.getPurpose().toUpperCase(), "PENDING")
                    .ifPresent(r -> { r.setStatus("VERIFIED"); r.setVerifiedAt(LocalDateTime.now()); otpRepository.save(r); });
                return "OTP verified successfully";
            } else {
                throw new RuntimeException("Invalid OTP");
            }
        }

        // Fallback to DB
        OtpRecord record = otpRepository
            .findTopByUserIdAndPurposeAndStatusOrderByCreatedAtDesc(
                request.getUserId(), request.getPurpose().toUpperCase(), "PENDING")
            .orElseThrow(() -> new RuntimeException("No pending OTP found. Please request a new OTP"));

        if (record.getExpiresAt().isBefore(LocalDateTime.now())) {
            record.setStatus("EXPIRED");
            otpRepository.save(record);
            throw new RuntimeException("OTP has expired");
        }
        if (record.getAttempts() >= 3) {
            record.setStatus("EXPIRED");
            otpRepository.save(record);
            throw new RuntimeException("Max attempts exceeded");
        }
        if (!record.getOtp().equals(request.getOtp())) {
            record.setAttempts(record.getAttempts() + 1);
            otpRepository.save(record);
            throw new RuntimeException("Invalid OTP. Attempts left: " + (3 - record.getAttempts()));
        }

        record.setStatus("VERIFIED");
        record.setVerifiedAt(LocalDateTime.now());
        otpRepository.save(record);
        return "OTP verified successfully";
    }

    public List<OtpRecord> getByUserId(Long userId) { return otpRepository.findByUserId(userId); }
    public List<OtpRecord> getByStatus(String status) { return otpRepository.findByStatus(status.toUpperCase()); }
    public List<OtpRecord> getAll() { return otpRepository.findAll(); }

    private String generateCode() {
        return String.format("%06d", new Random().nextInt(1000000));
    }
}
