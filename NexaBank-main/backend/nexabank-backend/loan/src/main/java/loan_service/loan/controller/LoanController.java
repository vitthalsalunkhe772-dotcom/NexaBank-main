package loan_service.loan.controller;

import loan_service.loan.dto.LoanRequest;
import loan_service.loan.entity.Loan;
import loan_service.loan.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/apply")
    public Loan applyLoan(@RequestBody LoanRequest request) { return loanService.applyLoan(request); }

    @PutMapping("/{id}/approve")
    public Loan approveLoan(@PathVariable Long id) { return loanService.approveLoan(id); }

    @PutMapping("/{id}/reject")
    public Loan rejectLoan(@PathVariable Long id) { return loanService.rejectLoan(id); }

    @PostMapping("/{id}/repay")
    public String repayEmi(@PathVariable Long id) { return loanService.repayEmi(id); }

    @GetMapping("/user/{userId}")
    public List<Loan> getLoansByUser(@PathVariable Long userId) { return loanService.getLoansByUser(userId); }

    @GetMapping("/{id}")
    public Loan getLoanById(@PathVariable Long id) { return loanService.getLoanById(id); }

    @GetMapping
    public List<Loan> getAllLoans() { return loanService.getAllLoans(); }

    @GetMapping("/status/{status}")
    public List<Loan> getLoansByStatus(@PathVariable String status) { return loanService.getLoansByStatus(status); }
}
