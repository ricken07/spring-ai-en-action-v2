package com.rickenbazolo.refund.domain;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class RefundPolicyInvariantTest {

  private static final LocalDate DATE = LocalDate.of(2024, 1, 1);

  @Test
  void shouldAcceptFullyPopulatedPolicy() {
    assertDoesNotThrow(() -> new RefundPolicy("P1", "v1", DATE, "BOOK", 30, true, "src"));
  }

  @Test
  void shouldRejectNullPolicyId() {
    assertThrows(
        NullPointerException.class, () -> new RefundPolicy(null, "v1", DATE, "BOOK", 30, true, "src"));
  }

  @Test
  void shouldRejectBlankPolicyId() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new RefundPolicy("  ", "v1", DATE, "BOOK", 30, true, "src"));
  }

  @Test
  void shouldRejectPolicyIdLongerThan64Characters() {
    String tooLong = "P".repeat(65);
    assertThrows(
        IllegalArgumentException.class,
        () -> new RefundPolicy(tooLong, "v1", DATE, "BOOK", 30, true, "src"));
  }

  @Test
  void shouldAcceptPolicyIdOf64Characters() {
    String limit = "P".repeat(64);
    assertDoesNotThrow(() -> new RefundPolicy(limit, "v1", DATE, "BOOK", 30, true, "src"));
  }

  @Test
  void shouldRejectNullProductType() {
    assertThrows(
        NullPointerException.class, () -> new RefundPolicy("P1", "v1", DATE, null, 30, true, "src"));
  }

  @Test
  void shouldRejectBlankProductType() {
    assertThrows(
        IllegalArgumentException.class, () -> new RefundPolicy("P1", "v1", DATE, "", 30, true, "src"));
  }

  @Test
  void shouldRejectNullSourceReference() {
    assertThrows(
        NullPointerException.class, () -> new RefundPolicy("P1", "v1", DATE, "BOOK", 30, true, null));
  }

  @Test
  void shouldRejectBlankSourceReference() {
    assertThrows(
        IllegalArgumentException.class,
        () -> new RefundPolicy("P1", "v1", DATE, "BOOK", 30, true, " "));
  }

  @Test
  void shouldKeepExistingChecks() {
    assertThrows(
        NullPointerException.class, () -> new RefundPolicy("P1", null, DATE, "BOOK", 30, true, "src"));
    assertThrows(
        NullPointerException.class, () -> new RefundPolicy("P1", "v1", null, "BOOK", 30, true, "src"));
    assertThrows(
        IllegalArgumentException.class,
        () -> new RefundPolicy("P1", "v1", DATE, "BOOK", -1, true, "src"));
  }
}
