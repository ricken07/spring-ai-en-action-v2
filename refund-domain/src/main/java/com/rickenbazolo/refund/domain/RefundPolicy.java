package com.rickenbazolo.refund.domain;

import java.time.LocalDate;
import java.util.Objects;

/**
 * A refund policy for one product type.
 *
 * @param policyId policy identifier, not blank, at most 64 characters
 * @param version policy version, not null
 * @param effectiveFrom date from which the policy applies, not null
 * @param productType product type the policy covers, not blank
 * @param standardWindowDays refund window in days, not negative
 * @param proofRequired true if the customer must give proof of purchase
 * @param sourceReference reference to the source document, not blank
 */
public record RefundPolicy(
    String policyId,
    String version,
    LocalDate effectiveFrom,
    String productType,
    int standardWindowDays,
    boolean proofRequired,
    String sourceReference) {

  private static final int MAX_POLICY_ID_LENGTH = 64;

  /**
   * Creates a refund policy and checks its values.
   *
   * @throws NullPointerException if a required value is null
   * @throws IllegalArgumentException if a text is blank, if {@code policyId} is longer than 64
   *     characters, or if the window is negative
   */
  public RefundPolicy {
    requireText(policyId, "policyId");
    if (policyId.length() > MAX_POLICY_ID_LENGTH) {
      throw new IllegalArgumentException("policyId too long");
    }
    Objects.requireNonNull(version);
    Objects.requireNonNull(effectiveFrom);
    requireText(productType, "productType");
    if (standardWindowDays < 0) throw new IllegalArgumentException("Negative window");
    requireText(sourceReference, "sourceReference");
  }

  /**
   * Checks that a text is not null and not blank.
   *
   * @param value the text to check
   * @param name the field name, used in the error message
   */
  private static void requireText(String value, String name) {
    Objects.requireNonNull(value, name);
    if (value.isBlank()) throw new IllegalArgumentException("Blank " + name);
  }
}
