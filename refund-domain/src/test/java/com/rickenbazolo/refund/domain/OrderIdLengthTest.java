package com.rickenbazolo.refund.domain;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class OrderIdLengthTest {

  @Test
  void shouldRejectOrderIdLongerThan64Characters() {
    assertThrows(IllegalArgumentException.class, () -> newOrder("a".repeat(65)));
  }

  @Test
  void shouldAcceptOrderIdOfExactly64Characters() {
    assertDoesNotThrow(() -> newOrder("a".repeat(64)));
  }

  private static Order newOrder(String orderId) {
    return new Order(
        orderId,
        "customer",
        "LAPTOP",
        LocalDate.now(),
        OrderStatus.DELIVERED,
        BigDecimal.ZERO,
        true);
  }
}
