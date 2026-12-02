package com.rabtech.order.adapters.memory;
import com.rabtech.order.application.port.NotificationPort;
import com.rabtech.order.domain.DomainEvent;
import java.util.*;
public final class InMemoryNotificationAdapter implements NotificationPort {
    private final List<DomainEvent> published = new ArrayList<>();
    public void publish(DomainEvent event) { published.add(event); }
    public List<DomainEvent> publishedEvents() { return List.copyOf(published); }
}
