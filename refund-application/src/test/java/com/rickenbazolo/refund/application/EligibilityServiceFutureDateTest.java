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

class EligibilityServiceFutureDateTest {

  private static final RefundPolicy POLICY =
      new RefundPolicy("P-TEST", "v-test", LocalDate.of(2026, 1, 1), "BOOK", 30, false, "test");

  private final EligibilityService service =
      new EligibilityService(
          (type, asOf) -> Optional.of(POLICY),
          Clock.fixed(Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC));

  private static Order orderPurchasedOn(String date) {
    return new Order(
        "CMD-T",
        "alice",
        "BOOK",
        LocalDate.parse(date),
        OrderStatus.DELIVERED,
        new BigDecimal("10.00"),
        true);
  }

  @Test
  void futurePurchaseDateIsRejectedWithDedicatedReason() {
    var decision = service.evaluate(orderPurchasedOn("2026-10-21"));
    assertFalse(decision.eligible());
    assertTrue(decision.reasons().contains("PURCHASE_DATE_IN_FUTURE"));
    assertFalse(decision.reasons().contains("OUTSIDE_STANDARD_WINDOW"));
  }

  @Test
  void purchaseDatedTodayStaysInWindow() {
    var decision = service.evaluate(orderPurchasedOn("2026-10-20"));
    assertTrue(decision.eligible());
    assertTrue(decision.reasons().isEmpty());
  }

  @Test
  void purchaseOlderThanWindowKeepsOutsideWindowReason() {
    var decision = service.evaluate(orderPurchasedOn("2026-09-19"));
    assertFalse(decision.eligible());
    assertTrue(decision.reasons().contains("OUTSIDE_STANDARD_WINDOW"));
    assertFalse(decision.reasons().contains("PURCHASE_DATE_IN_FUTURE"));
  }
}
