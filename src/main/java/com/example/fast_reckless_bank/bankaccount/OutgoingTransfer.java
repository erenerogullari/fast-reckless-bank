package com.example.fast_reckless_bank.bankaccount;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record OutgoingTransfer(
    UUID targetAccountId,
    BigDecimal amount,
    Instant createdAt
) {}
