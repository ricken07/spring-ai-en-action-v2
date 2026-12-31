package com.rickenbazolo.refund.domain;

import java.time.LocalDate;
import java.util.Objects;

public record RefundPolicy(
    String policyId,
    String version,
    LocalDate effectiveFrom,
    String productType,
    int standardWindowDays,
    boolean proofRequired,
    String sourceReference) {
  private static final int MAX_POLICY_ID_LENGTH = 64;

  public RefundPolicy {
    requireText(policyId, "policyId");
    if (policyId.length() > MAX_POLICY_ID_LENGTH) {
      throw new IllegalArgumentException(
          "policyId longer than " + MAX_POLICY_ID_LENGTH + " characters");
    }
    Objects.requireNonNull(version);
    Objects.requireNonNull(effectiveFrom);
    requireText(productType, "productType");
    if (standardWindowDays < 0) throw new IllegalArgumentException("Negative window");
    requireText(sourceReference, "sourceReference");
  }

  private static void requireText(String value, String name) {
    Objects.requireNonNull(value, name);
    if (value.isBlank()) throw new IllegalArgumentException("Blank " + name);
  }
}
