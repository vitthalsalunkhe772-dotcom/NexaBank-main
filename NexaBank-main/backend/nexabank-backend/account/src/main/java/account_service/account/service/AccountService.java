package account_service.account.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import account_service.account.entity.Account;
import account_service.account.repository.AccountRepository;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;

    public Account createAccount(Long userId) {
        Account account = new Account();
        account.setUserId(userId);
        account.setBalance(0.0);

        return accountRepository.save(account);
    }

    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    public void updateBalance(Long id, Double newBalance) {
        Account account = getAccount(id);
        account.setBalance(newBalance);
        accountRepository.save(account);
    }
}