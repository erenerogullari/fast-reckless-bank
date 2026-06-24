package com.example.fast_reckless_bank.bankaccount;

import com.example.fast_reckless_bank.customer.CustomerService;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class BankAccountService {

    private final BankAccountRepository bankAccountRepository;
    private final CustomerService customerService;

    public BankAccountService(
        BankAccountRepository bankAccountRepository,
        CustomerService customerService
    ) {
        this.bankAccountRepository = bankAccountRepository;
        this.customerService = customerService;
    }

    public BankAccount createAccount(UUID customerId, String name) {
        this.customerService.getCustomer(customerId);

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Account name must not be empty"
            );
        }

        BankAccount account = new BankAccount(customerId, name.trim());

        return this.bankAccountRepository.save(account);
    }

    public BankAccount getAccount(UUID accountId) {
        return findRequiredAccount(accountId);
    }

    public List<BankAccount> getCustomerAccounts(UUID customerId) {
        this.customerService.getCustomer(customerId);

        return this.bankAccountRepository.findByCustomerId(customerId);
    }

    public synchronized BankAccount deposit(UUID accountId, BigDecimal amount) {
        validateAmount(amount);

        BankAccount account = findRequiredAccount(accountId);
        account.deposit(amount);

        return account;
    }

    public synchronized BankAccount withdraw(
        UUID accountId,
        BigDecimal amount
    ) {
        validateAmount(amount);

        BankAccount account = findRequiredAccount(accountId);

        // Only withdraw when sufficient funds
        if (account.getBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "The account has insufficient funds"
            );
        }

        account.withdraw(amount);

        return account;
    }

    public synchronized void transfer(
        UUID sourceAccountId,
        UUID targetAccountId,
        BigDecimal amount
    ) {
        validateAmount(amount);

        if (sourceAccountId.equals(targetAccountId)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Source and target accounts must be different"
            );
        }

        BankAccount sourceAccount = findRequiredAccount(sourceAccountId);
        BankAccount targetAccount = findRequiredAccount(targetAccountId);

        // Only transfer when sufficient funds
        if (sourceAccount.getBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "The source account has insufficient funds"
            );
        }

        sourceAccount.withdraw(amount);
        targetAccount.deposit(amount);

        // Recor the outgoing transfer on success
        sourceAccount.recordOutgoingTransfer(targetAccountId, amount);
    }

    private BankAccount findRequiredAccount(UUID accountId) {
        return this.bankAccountRepository
            .findById(accountId)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Bank account not found: " + accountId
                )
            );
    }

    private void validateAmount(BigDecimal amount) {
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Amount must be greater than zero"
            );
        }
    }
}
