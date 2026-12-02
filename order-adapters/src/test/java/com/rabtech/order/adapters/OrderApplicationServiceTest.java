package com.rabtech.order.adapters;
import com.rabtech.order.adapters.memory.*;
import com.rabtech.order.application.OrderApplicationService;
import com.rabtech.order.domain.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;

class OrderApplicationServiceTest {
    @Test void persistsOrderAndPublishesDomainEvent() {
        var repository = new InMemoryOrderRepository();
        var notifications = new InMemoryNotificationAdapter();
        var time = (com.rabtech.order.application.port.TimeProvider) () -> Instant.parse("2026-12-01T10:00:00Z");
        var service = new OrderApplicationService(repository, notifications, time);
        var id = service.createOrder();
        service.addLine(id, "BOOK-1", 2, new BigDecimal("15.00"));
        service.confirm(id);
        assertEquals(OrderStatus.CONFIRMED, repository.findById(id).orElseThrow().status());
        assertEquals(1, notifications.publishedEvents().size());
        assertInstanceOf(OrderConfirmed.class, notifications.publishedEvents().get(0));
    }
}
