package com.rabtech.order.domain;
import java.math.BigDecimal;
import java.util.Objects;
/** Immutable snapshot of a product's unit price at the time it is added. */
public record OrderLine(String productId, int quantity, BigDecimal unitPrice) {
    public OrderLine {
        if (productId == null || productId.isBlank()) throw new IllegalArgumentException("productId is required");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be a positive whole number");
        Objects.requireNonNull(unitPrice, "unitPrice");
        if (unitPrice.signum() < 0) throw new IllegalArgumentException("unitPrice cannot be negative");
        unitPrice = unitPrice.stripTrailingZeros();
    }
    public BigDecimal subtotal() { return unitPrice.multiply(BigDecimal.valueOf(quantity)); }
}
