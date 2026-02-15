package Bank.src.main.java.com.yashkhetan.Bank.controller;

import com.yashkhetan.Bank.entity.Account;
import org.springframework.web.bind.annotation.*;
import com.yashkhetan.Bank.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping("/create")
    public Account createAccount(
            @RequestParam String holdername,
            @RequestParam String accountnumber
    ){
        return accountService.createAccount(accountnumber, holdername);
    }

    @PostMapping("/deposit")
    public Account deposit(
            @RequestParam Long accountid,
            @RequestParam Double amount ){
        return accountService.deposit(accountid, amount);
    }

}
