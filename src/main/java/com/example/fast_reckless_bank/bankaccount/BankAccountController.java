package com.example.fast_reckless_bank.bankaccount;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {

    private final BankAccountService bankAccountService;

    public BankAccountController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BankAccount createAccount(
        @RequestParam UUID customerId,
        @RequestParam String name
    ) {
        return this.bankAccountService.createAccount(customerId, name);
    }

    @GetMapping("/{accountId}")
    public BankAccount getAccount(@PathVariable UUID accountId) {
        return this.bankAccountService.getAccount(accountId);
    }

    @GetMapping
    public List<BankAccount> getCustomerAccounts(
        @RequestParam UUID customerId
    ) {
        return this.bankAccountService.getCustomerAccounts(customerId);
    }

    @PostMapping("/{accountId}/deposits")
    public BankAccount deposit(
        @PathVariable UUID accountId,
        @RequestParam BigDecimal amount
    ) {
        return this.bankAccountService.deposit(accountId, amount);
    }

    @PostMapping("/{accountId}/withdrawals")
    public BankAccount withdraw(
        @PathVariable UUID accountId,
        @RequestParam BigDecimal amount
    ) {
        return this.bankAccountService.withdraw(accountId, amount);
    }

    @PostMapping("/{sourceAccountId}/transfers")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void transfer(
        @PathVariable UUID sourceAccountId,
        @RequestParam UUID targetAccountId,
        @RequestParam BigDecimal amount
    ) {
        this.bankAccountService.transfer(
            sourceAccountId,
            targetAccountId,
            amount
        );
    }
}
