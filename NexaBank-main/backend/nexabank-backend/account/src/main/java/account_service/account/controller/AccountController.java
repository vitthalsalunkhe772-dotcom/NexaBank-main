package account_service.account.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import account_service.account.dto.AccountRequest;
import account_service.account.entity.Account;
import account_service.account.service.AccountService;

@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public Account createAccount(@RequestBody AccountRequest request) {
        return accountService.createAccount(request.getUserId());
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id) {
        return accountService.getAccount(id);
    }

    @PutMapping("/{id}/balance")
    public String updateBalance(@PathVariable Long id,
                                @RequestParam Double amount) {
        accountService.updateBalance(id, amount);
        return "Balance updated";
    }
}