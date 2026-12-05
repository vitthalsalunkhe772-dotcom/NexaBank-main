package deposit_service.deposit.service;
import deposit_service.deposit.dto.DepositRequest;
import deposit_service.deposit.entity.FixedDeposit;
import deposit_service.deposit.repository.FixedDepositRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service @RequiredArgsConstructor
public class DepositService {
    private final FixedDepositRepository depositRepository;

    public FixedDeposit createFd(DepositRequest request) {
        int n = getCompoundingN(request.getCompoundingFrequency());
        double rate = request.getInterestRate() / 100.0 / n;
        double periods = (double) request.getTenureMonths() / 12.0 * n;
        double maturity = request.getPrincipalAmount() * Math.pow(1 + rate, periods);

        FixedDeposit fd = new FixedDeposit();
        fd.setUserId(request.getUserId());
        fd.setAccountId(request.getAccountId());
        fd.setFdNumber("FD" + String.format("%010d", new Random().nextLong(10000000000L)));
        fd.setPrincipalAmount(request.getPrincipalAmount());
        fd.setInterestRate(request.getInterestRate());
        fd.setTenureMonths(request.getTenureMonths());
        fd.setCompoundingFrequency(request.getCompoundingFrequency() != null ? request.getCompoundingFrequency().toUpperCase() : "QUARTERLY");
        fd.setMaturityAmount(Math.round(maturity * 100.0) / 100.0);
        fd.setAutoRenew(request.isAutoRenew());
        fd.setStatus("ACTIVE");
        fd.setPenaltyOnPrematureWithdrawal(1.0);
        fd.setStartDate(LocalDate.now());
        fd.setMaturityDate(LocalDate.now().plusMonths(request.getTenureMonths()));
        fd.setCreatedAt(LocalDateTime.now());
        return depositRepository.save(fd);
    }

    public FixedDeposit prematureClose(Long id) {
        FixedDeposit fd = getById(id);
        if (!fd.getStatus().equals("ACTIVE")) throw new RuntimeException("FD is not active");
        fd.setStatus("PREMATURELY_CLOSED");
        fd.setClosedAt(LocalDateTime.now());
        return depositRepository.save(fd);
    }

    public FixedDeposit renewFd(Long id) {
        FixedDeposit fd = getById(id);
        fd.setStatus("RENEWED");
        fd.setStartDate(LocalDate.now());
        fd.setMaturityDate(LocalDate.now().plusMonths(fd.getTenureMonths()));
        fd.setCreatedAt(LocalDateTime.now());
        fd.setClosedAt(null);
        return depositRepository.save(fd);
    }

    public FixedDeposit getById(Long id) {
        return depositRepository.findById(id).orElseThrow(() -> new RuntimeException("FD not found"));
    }
    public List<FixedDeposit> getByUserId(Long userId) { return depositRepository.findByUserId(userId); }
    public List<FixedDeposit> getActiveByUserId(Long userId) { return depositRepository.findByUserIdAndStatus(userId, "ACTIVE"); }
    public List<FixedDeposit> getByStatus(String status) { return depositRepository.findByStatus(status.toUpperCase()); }
    public List<FixedDeposit> getAll() { return depositRepository.findAll(); }

    private int getCompoundingN(String freq) {
        if (freq == null) return 4;
        return switch (freq.toUpperCase()) {
            case "MONTHLY" -> 12;
            case "ANNUALLY" -> 1;
            default -> 4;
        };
    }
}
