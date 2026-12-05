package loan_service.loan.service;

import loan_service.loan.dto.LoanRequest;
import loan_service.loan.entity.Loan;
import loan_service.loan.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository loanRepository;

    public Loan applyLoan(LoanRequest request) {
        double emi = calculateEmi(request.getPrincipal(), request.getInterestRate(), request.getTenureMonths());
        Loan loan = new Loan();
        loan.setUserId(request.getUserId());
        loan.setAccountId(request.getAccountId());
        loan.setPrincipal(request.getPrincipal());
        loan.setInterestRate(request.getInterestRate());
        loan.setTenureMonths(request.getTenureMonths());
        loan.setEmiAmount(Math.round(emi * 100.0) / 100.0);
        loan.setRemainingAmount(request.getPrincipal());
        loan.setStatus("PENDING");
        loan.setAppliedAt(LocalDateTime.now());
        return loanRepository.save(loan);
    }

    public Loan approveLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new RuntimeException("Loan not found"));
        if (!loan.getStatus().equals("PENDING")) throw new RuntimeException("Only PENDING loans can be approved");
        loan.setStatus("APPROVED");
        loan.setApprovedAt(LocalDateTime.now());
        return loanRepository.save(loan);
    }

    public Loan rejectLoan(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new RuntimeException("Loan not found"));
        if (!loan.getStatus().equals("PENDING")) throw new RuntimeException("Only PENDING loans can be rejected");
        loan.setStatus("REJECTED");
        return loanRepository.save(loan);
    }

    public String repayEmi(Long loanId) {
        Loan loan = loanRepository.findById(loanId).orElseThrow(() -> new RuntimeException("Loan not found"));
        if (!loan.getStatus().equals("APPROVED")) throw new RuntimeException("Loan is not active");
        double remaining = loan.getRemainingAmount() - loan.getEmiAmount();
        if (remaining <= 0) {
            loan.setRemainingAmount(0.0);
            loan.setStatus("CLOSED");
            loanRepository.save(loan);
            return "Loan fully repaid and closed!";
        } else {
            loan.setRemainingAmount(Math.round(remaining * 100.0) / 100.0);
            loanRepository.save(loan);
            return "EMI paid successfully. Remaining amount: " + loan.getRemainingAmount();
        }
    }

    public List<Loan> getLoansByUser(Long userId) { return loanRepository.findByUserId(userId); }
    public Loan getLoanById(Long loanId) { return loanRepository.findById(loanId).orElseThrow(() -> new RuntimeException("Loan not found")); }
    public List<Loan> getAllLoans() { return loanRepository.findAll(); }
    public List<Loan> getLoansByStatus(String status) { return loanRepository.findByStatus(status); }

    private double calculateEmi(double principal, double annualRate, int months) {
        double monthlyRate = annualRate / (12 * 100);
        return (principal * monthlyRate * Math.pow(1 + monthlyRate, months)) / (Math.pow(1 + monthlyRate, months) - 1);
    }
}
