package com.rabtech.order.domain;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;

public final class Order {
    private final UUID id;
    private final List<OrderLine> lines = new ArrayList<>();
    private final List<DomainEvent> pendingEvents = new ArrayList<>();
    private OrderStatus status;

    private Order(UUID id) { this.id = Objects.requireNonNull(id); this.status = OrderStatus.DRAFT; }
    public static Order create(UUID id) { return new Order(id); }

    public void addLine(OrderLine line) {
        requireStatus(OrderStatus.DRAFT, "Only draft orders can be changed");
        lines.add(Objects.requireNonNull(line));
    }

    public void confirm(Instant now) {
        requireStatus(OrderStatus.DRAFT, "Only draft orders can be confirmed");
        if (lines.isEmpty()) throw new IllegalStateException("An order must contain at least one line before confirmation");
        status = OrderStatus.CONFIRMED;
        pendingEvents.add(new OrderConfirmed(id, Objects.requireNonNull(now)));
    }

    public void recordPayment(Instant now) {
        if (status == OrderStatus.CANCELLED) throw new IllegalStateException("A cancelled order cannot be paid");
        requireStatus(OrderStatus.CONFIRMED, "Only confirmed orders can be paid");
        status = OrderStatus.PAID;
        pendingEvents.add(new PaymentRecorded(id, Objects.requireNonNull(now)));
    }

    public void cancel(Instant now) {
        if (status == OrderStatus.PAID) throw new IllegalStateException("A paid order cannot be cancelled");
        requireStatus(OrderStatus.DRAFT, OrderStatus.CONFIRMED);
        status = OrderStatus.CANCELLED;
        pendingEvents.add(new OrderCancelled(id, Objects.requireNonNull(now)));
    }

    private void requireStatus(OrderStatus expected, String message) {
        if (status != expected) throw new IllegalStateException(message);
    }
    private void requireStatus(OrderStatus first, OrderStatus second) {
        if (status != first && status != second) throw new IllegalStateException("Invalid order state transition from " + status);
    }

    public BigDecimal total() {
        return lines.stream().map(OrderLine::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public UUID id() { return id; }
    public OrderStatus status() { return status; }
    public List<OrderLine> lines() { return List.copyOf(lines); }
    public List<DomainEvent> pullEvents() {
        List<DomainEvent> result = List.copyOf(pendingEvents);
        pendingEvents.clear();
        return result;
    }
}
