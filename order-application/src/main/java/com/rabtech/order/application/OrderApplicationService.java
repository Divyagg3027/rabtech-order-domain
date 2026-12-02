package com.rabtech.order.application;

import com.rabtech.order.application.port.*;
import com.rabtech.order.domain.*;
import java.math.BigDecimal;
import java.util.UUID;

public final class OrderApplicationService {
    private final OrderRepository orders;
    private final NotificationPort notifications;
    private final TimeProvider time;

    public OrderApplicationService(OrderRepository orders, NotificationPort notifications, TimeProvider time) {
        this.orders = orders; this.notifications = notifications; this.time = time;
    }
    public UUID createOrder() {
        UUID id = UUID.randomUUID();
        orders.save(Order.create(id));
        return id;
    }
    public void addLine(UUID id, String productId, int quantity, BigDecimal unitPrice) {
        Order order = load(id);
        order.addLine(new OrderLine(productId, quantity, unitPrice));
        orders.save(order);
    }
    public void confirm(UUID id) { change(id, order -> order.confirm(time.now())); }
    public void pay(UUID id) { change(id, order -> order.recordPayment(time.now())); }
    public void cancel(UUID id) { change(id, order -> order.cancel(time.now())); }

    private void change(UUID id, java.util.function.Consumer<Order> action) {
        Order order = load(id);
        action.accept(order);
        orders.save(order);
        order.pullEvents().forEach(notifications::publish);
    }
    private Order load(UUID id) {
        return orders.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }
}
