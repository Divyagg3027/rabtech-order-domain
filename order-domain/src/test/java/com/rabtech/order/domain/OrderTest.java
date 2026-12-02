package com.rabtech.order.domain;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    private final Instant now = Instant.parse("2026-12-01T10:00:00Z");
    @Test void cannotConfirmEmptyOrder() {
        Order order = Order.create(UUID.randomUUID());
        assertThrows(IllegalStateException.class, () -> order.confirm(now));
    }
    @Test void quantityMustBePositiveWholeNumber() {
        assertThrows(IllegalArgumentException.class, () -> new OrderLine("P1", 0, new BigDecimal("10")));
        assertThrows(IllegalArgumentException.class, () -> new OrderLine("P1", -2, new BigDecimal("10")));
    }
    @Test void totalUsesImmutableLinePricesAndQuantities() {
        Order order = Order.create(UUID.randomUUID());
        order.addLine(new OrderLine("P1", 2, new BigDecimal("12.50")));
        order.addLine(new OrderLine("P2", 1, new BigDecimal("5")));
        assertEquals(0, new BigDecimal("30.00").compareTo(order.total()));
    }
    @Test void validLifecycleEmitsEvents() {
        Order order = Order.create(UUID.randomUUID());
        order.addLine(new OrderLine("P1", 1, new BigDecimal("20")));
        order.confirm(now); order.recordPayment(now);
        assertEquals(OrderStatus.PAID, order.status());
        assertEquals(2, order.pullEvents().size());
    }
    @Test void cancelledOrderCannotBePaid() {
        Order order = Order.create(UUID.randomUUID());
        order.addLine(new OrderLine("P1", 1, new BigDecimal("20")));
        order.cancel(now);
        assertThrows(IllegalStateException.class, () -> order.recordPayment(now));
    }
    @Test void paidOrderCannotReturnToDraftOrBeChanged() {
        Order order = Order.create(UUID.randomUUID());
        order.addLine(new OrderLine("P1", 1, new BigDecimal("20")));
        order.confirm(now); order.recordPayment(now);
        assertThrows(IllegalStateException.class, () -> order.addLine(new OrderLine("P2", 1, BigDecimal.ONE)));
        assertThrows(IllegalStateException.class, () -> order.cancel(now));
    }
    @Test void cancelledOrderCannotBeConfirmedAgain() {
        Order order = Order.create(UUID.randomUUID());
        order.addLine(new OrderLine("P1", 1, BigDecimal.ONE)); order.cancel(now);
        assertThrows(IllegalStateException.class, () -> order.confirm(now));
    }
}
