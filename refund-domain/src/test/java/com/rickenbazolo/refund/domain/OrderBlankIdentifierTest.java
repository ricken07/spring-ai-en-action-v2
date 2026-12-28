package com.rickenbazolo.refund.domain;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class OrderBlankIdentifierTest {

  @Test
  void shouldRejectNullOrderId() {
    assertThrows(NullPointerException.class, () -> newOrder(null, "customer", "LAPTOP"));
  }

  @Test
  void shouldRejectBlankOrderId() {
    assertThrows(IllegalArgumentException.class, () -> newOrder("  \t", "customer", "LAPTOP"));
  }

  @Test
  void shouldRejectEmptyOrderId() {
    assertThrows(IllegalArgumentException.class, () -> newOrder("", "customer", "LAPTOP"));
  }

  @Test
  void shouldRejectNullCustomerId() {
    assertThrows(NullPointerException.class, () -> newOrder("order", null, "LAPTOP"));
  }

  @Test
  void shouldRejectBlankCustomerId() {
    assertThrows(IllegalArgumentException.class, () -> newOrder("order", " \n", "LAPTOP"));
  }

  @Test
  void shouldRejectEmptyCustomerId() {
    assertThrows(IllegalArgumentException.class, () -> newOrder("order", "", "LAPTOP"));
  }

  @Test
  void shouldRejectNullProductType() {
    assertThrows(NullPointerException.class, () -> newOrder("order", "customer", null));
  }

  @Test
  void shouldRejectBlankProductType() {
    assertThrows(IllegalArgumentException.class, () -> newOrder("order", "customer", "\t "));
  }

  @Test
  void shouldRejectEmptyProductType() {
    assertThrows(IllegalArgumentException.class, () -> newOrder("order", "customer", ""));
  }

  @Test
  void shouldAcceptNonBlankIdentifiers() {
    assertDoesNotThrow(() -> newOrder("order id", "customer id", "LAP TOP"));
  }

  private static Order newOrder(String orderId, String customerId, String productType) {
    return new Order(
        orderId,
        customerId,
        productType,
        LocalDate.now(),
        OrderStatus.DELIVERED,
        BigDecimal.ZERO,
        true);
  }
}
