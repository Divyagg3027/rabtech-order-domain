package com.rabtech.order.adapters.memory;
import com.rabtech.order.application.port.OrderRepository;
import com.rabtech.order.domain.Order;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
public final class InMemoryOrderRepository implements OrderRepository {
    private final Map<UUID, Order> data = new ConcurrentHashMap<>();
    public void save(Order order) { data.put(order.id(), order); }
    public Optional<Order> findById(UUID id) { return Optional.ofNullable(data.get(id)); }
}
