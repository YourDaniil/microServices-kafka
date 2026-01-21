package ru.demo.common.events;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record OrderCreatedEvent(
        UUID orderUuid,
        BigDecimal amount,
        String currency,
        long userId,
        Instant createdAt
) {}