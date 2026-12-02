package com.rabtech.order.domain;
import java.time.Instant;
import java.util.UUID;
public record PaymentRecorded(UUID orderId, Instant occurredAt) implements DomainEvent {}
