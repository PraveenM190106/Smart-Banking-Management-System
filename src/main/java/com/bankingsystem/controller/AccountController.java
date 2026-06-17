package com.bankingsystem.controller;

import com.bankingsystem.model.Account;
import com.bankingsystem.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping("/create")
    public Account createAccount(@RequestBody Account account) {

        return accountService.createAccount(account);

    }
    @GetMapping("/balance/{id}")
    public Double getBalance(@PathVariable Long id) {

        Account account = accountService.getAccount(id);

        if (account == null) {
            return 0.0;
        }

        return account.getBalance();
    }
    @PostMapping("/deposit/{id}/{amount}")
    public Account deposit(
            @PathVariable Long id,
            @PathVariable Double amount) {

        return accountService.deposit(id, amount);
    }
    @PostMapping("/withdraw/{id}/{amount}")
    public Account withdraw(
            @PathVariable Long id,
            @PathVariable Double amount) {

        return accountService.withdraw(id, amount);
    }
    @PostMapping("/transfer/{fromId}/{toId}/{amount}")
    public String transfer(
            @PathVariable Long fromId,
            @PathVariable Long toId,
            @PathVariable Double amount) {

        return accountService.transfer(fromId, toId, amount);
    }
}
