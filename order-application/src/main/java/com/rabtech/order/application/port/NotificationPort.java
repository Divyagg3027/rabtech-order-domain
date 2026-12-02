package com.rabtech.order.application.port;
import com.rabtech.order.domain.DomainEvent;
public interface NotificationPort { void publish(DomainEvent event); }
