package com.rickenbazolo.refund.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class RefundWithholdingTest {

  private static Order order(String amount, boolean proof) {
    return new Order(
        "id",
        "alice",
        "LAPTOP",
        LocalDate.now(),
        OrderStatus.DELIVERED,
        new BigDecimal(amount),
        proof);
  }

  @Test
  void shouldWithholdTenPercentWithoutProof() {
    assertEquals(new BigDecimal("10.00"), RefundWithholding.compute(order("100.00", false)));
  }

  @Test
  void shouldWithholdNothingWithProof() {
    assertEquals(new BigDecimal("0.00"), RefundWithholding.compute(order("100.00", true)));
  }

  @Test
  void shouldWithholdNothingOnZeroAmount() {
    assertEquals(new BigDecimal("0.00"), RefundWithholding.compute(order("0", false)));
  }

  @Test
  void shouldRoundToTheCent() {
    assertEquals(new BigDecimal("3.33"), RefundWithholding.compute(order("33.33", false)));
    assertEquals(new BigDecimal("1.01"), RefundWithholding.compute(order("10.05", false)));
  }

  @Test
  void shouldReturnScaleTwo() {
    assertEquals(2, RefundWithholding.compute(order("50", false)).scale());
    assertEquals(2, RefundWithholding.compute(order("50", true)).scale());
  }

  @Test
  void shouldRejectNullOrder() {
    assertThrows(NullPointerException.class, () -> RefundWithholding.compute(null));
  }
}
