package com.example.fast_reckless_bank.bankaccount;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.List;
import java.util.UUID;

public class BankAccount {

    private static final int MAX_OUTGOING_TRANSFERS = 50;

    private final UUID id;
    private final UUID customerId;
    private final String name;
    private volatile BigDecimal balance;
    private final ArrayDeque<OutgoingTransfer> outgoingTransfers;

    public BankAccount(UUID customerId, String name) {
        this.id = UUID.randomUUID();
        this.customerId = customerId;
        this.name = name;
        this.balance = BigDecimal.ZERO;
        this.outgoingTransfers = new ArrayDeque<>(MAX_OUTGOING_TRANSFERS);
    }

    public UUID getId() {
        return this.id;
    }

    public UUID getCustomerId() {
        return this.customerId;
    }

    public String getName() {
        return this.name;
    }

    public BigDecimal getBalance() {
        return this.balance;
    }

    public synchronized List<OutgoingTransfer> getOutgoingTransfers() {
        return List.copyOf(this.outgoingTransfers);
    }

    synchronized void recordOutgoingTransfer(
        UUID targetAccountId,
        BigDecimal amount
    ) {
        if (this.outgoingTransfers.size() >= MAX_OUTGOING_TRANSFERS) {
            this.outgoingTransfers.removeFirst();
        }

        this.outgoingTransfers.addLast(
            new OutgoingTransfer(targetAccountId, amount, Instant.now())
        );
    }

    void deposit(BigDecimal amount) {
        this.balance = this.balance.add(amount);
    }

    void withdraw(BigDecimal amount) {
        this.balance = this.balance.subtract(amount);
    }
}
