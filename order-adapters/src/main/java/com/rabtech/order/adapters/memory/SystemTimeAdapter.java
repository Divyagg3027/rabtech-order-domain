package com.rabtech.order.adapters.memory;
import com.rabtech.order.application.port.TimeProvider;
import java.time.Instant;
public final class SystemTimeAdapter implements TimeProvider { public Instant now() { return Instant.now(); } }
