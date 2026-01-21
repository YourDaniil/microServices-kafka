package ru.demo.common.events;

import java.time.Instant;
import java.util.UUID;

public record PaymentProcessedEvent(
        UUID orderUuid,
        boolean isSuccess,
        String failReason,   // Nullable. Заполняем, если isSuccess = false
        Instant processedAt
) {}