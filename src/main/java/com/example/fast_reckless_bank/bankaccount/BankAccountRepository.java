package com.example.fast_reckless_bank.bankaccount;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class BankAccountRepository {

    private final ConcurrentHashMap<UUID, BankAccount> accounts =
        new ConcurrentHashMap<>();

    public BankAccount save(BankAccount account) {
        this.accounts.put(account.getId(), account);

        return account;
    }

    public Optional<BankAccount> findById(UUID accountId) {
        return Optional.ofNullable(this.accounts.get(accountId));
    }

    public List<BankAccount> findByCustomerId(UUID customerId) {
        return this.accounts
            .values()
            .stream()
            .filter(account -> account.getCustomerId().equals(customerId))
            .toList();
    }
}
