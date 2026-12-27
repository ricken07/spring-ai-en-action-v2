package com.rickenbazolo.refund.application;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.rickenbazolo.refund.domain.Order;
import com.rickenbazolo.refund.domain.OrderStatus;
import com.rickenbazolo.refund.domain.RefundPolicy;
import java.math.BigDecimal;
import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.Optional;
import org.junit.jupiter.api.Test;

class EligibilityServiceZeroAmountTest {

  private static final RefundPolicy POLICY =
      new RefundPolicy("P-TEST", "v-test", LocalDate.of(2026, 1, 1), "BOOK", 30, false, "test");

  private final EligibilityService service =
      new EligibilityService(
          (type, asOf) -> Optional.of(POLICY),
          Clock.fixed(Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC));

  private static Order orderWithAmount(BigDecimal amount) {
    return new Order(
        "CMD-T",
        "alice",
        "BOOK",
        LocalDate.parse("2026-10-20"),
        OrderStatus.DELIVERED,
        amount,
        true);
  }

  @Test
  void zeroAmountIsRejectedWithNothingToRefund() {
    var decision = service.evaluate(orderWithAmount(BigDecimal.ZERO));
    assertFalse(decision.eligible());
    assertTrue(decision.reasons().contains("NOTHING_TO_REFUND"));
  }

  @Test
  void zeroAmountWithScaleIsRejectedWithNothingToRefund() {
    var decision = service.evaluate(orderWithAmount(new BigDecimal("0.00")));
    assertFalse(decision.eligible());
    assertTrue(decision.reasons().contains("NOTHING_TO_REFUND"));
  }

  @Test
  void positiveAmountStaysEligible() {
    var decision = service.evaluate(orderWithAmount(new BigDecimal("10.00")));
    assertTrue(decision.eligible());
    assertTrue(decision.reasons().isEmpty());
  }
}
