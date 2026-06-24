package com.example.fast_reckless_bank.customer;

import java.time.Instant;
import java.util.UUID;

public class Customer {

    private final UUID id;
    private final String email;
    private final Instant createdAt;

    public Customer(String email) {
        this.id = UUID.randomUUID();
        this.email = email;
        this.createdAt = Instant.now();
    }

    public UUID getId() {
        return this.id;
    }

    public String getEmail() {
        return this.email;
    }

    public Instant getCreatedAt() {
        return this.createdAt;
    }
}
