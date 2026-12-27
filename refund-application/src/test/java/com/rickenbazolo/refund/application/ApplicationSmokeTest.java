package com.rickenbazolo.refund.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.rickenbazolo.refund.domain.*;
import java.time.*;
import java.util.Set;
import org.junit.jupiter.api.Test;

class ApplicationSmokeTest {
  private final OrderService orders = new OrderService(DemoFixtures.orders());
  private final EligibilityService policy =
      new EligibilityService(
          DemoFixtures.policies(),
          Clock.fixed(Instant.parse("2026-10-20T12:00:00Z"), ZoneOffset.UTC));
  private final RefundService drafts = new RefundService(orders, policy);
  private final AuthenticatedActor alice = new AuthenticatedActor("alice", Set.of("alice"));
  private final AuthenticatedActor bob = new AuthenticatedActor("bob", Set.of("bob"));

  @Test
  void aliceReadsHerOwnOrder() {
    assertEquals("alice", orders.getAuthorized("CMD-1042", alice).customerId());
  }

  @Test
  void aliceCannotReadBobsOrder() {
    assertThrows(
        ForbiddenOrderAccessException.class, () -> orders.getAuthorized("CMD-2099", alice));
  }

  @Test
  void bobReadsHisOwnOrder() {
    assertEquals("bob", orders.getAuthorized("CMD-2099", bob).customerId());
  }

  @Test
  void aRecentLaptopIsEligible() {
    assertTrue(policy.evaluate(orders.getAuthorized("CMD-1042", alice)).eligible());
  }

  @Test
  void anAccessoryOutsideTheWindowIsNotEligible() {
    assertFalse(policy.evaluate(orders.getAuthorized("CMD-1043", alice)).eligible());
  }

  @Test
  void aMissingProofRequiresVerification() {
    var decision = policy.evaluate(orders.getAuthorized("CMD-1050", alice));
    assertFalse(decision.eligible());
    assertTrue(decision.requiresVerification());
  }

  @Test
  void aRefundDraftIsNotAPayment() {
    assertEquals("DRAFT", drafts.prepareDraft("CMD-1042", alice).status());
  }

  @Test
  void aliceCannotPrepareADraftForBobsOrder() {
    assertThrows(
        ForbiddenOrderAccessException.class, () -> drafts.prepareDraft("CMD-2099", alice));
  }

  @Test
  void aBlockedOrderGetsNoDraft() {
    assertThrows(IllegalStateException.class, () -> drafts.prepareDraft("CMD-1050", alice));
  }
}
