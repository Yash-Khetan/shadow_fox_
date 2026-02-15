package Bank.src.main.java.com.yashkhetan.Bank.service;

import com.yashkhetan.Bank.entity.Account;
import org.springframework.stereotype.Service;
import Bank.src.main.java.com.yashkhetan.Bank.repository.AccountRepository;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(String accountnumber, String holdername){
        Account account = new Account(holdername, accountnumber);

        return accountRepository.save(account);
    }
    public Account deposit(Long accountid, double amount){
        Account account = accountRepository.findById(accountid)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        account.setBalance(account.getBalance() + amount);

        return accountRepository.save(account);


    }

}
