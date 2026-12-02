package com.rabtech.order.domain;
import java.time.Instant;
import java.util.UUID;
public interface DomainEvent {
    UUID orderId();
    Instant occurredAt();
}
