package com.rickenbazolo.refund.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/** Computes the amount withheld from a refund. */
public final class RefundWithholding {

  private static final BigDecimal RATE = new BigDecimal("0.10");
  private static final int SCALE = 2;
  private static final RoundingMode ROUNDING = RoundingMode.HALF_UP;

  private RefundWithholding() {}

  /**
   * Computes the withholding for a refund.
   *
   * <p>Without proof, the withholding is 10 % of the order amount, rounded to the cent (HALF_UP).
   * With proof, the withholding is zero. The result always has a scale of 2.
   *
   * @param orderAmount the order amount, not null and not negative
   * @param proofProvided true if the customer gave a proof
   * @return the withholding amount, with a scale of 2
   * @throws NullPointerException if the amount is null
   * @throws IllegalArgumentException if the amount is negative
   */
  public static BigDecimal compute(BigDecimal orderAmount, boolean proofProvided) {
    Objects.requireNonNull(orderAmount);
    if (orderAmount.signum() < 0) throw new IllegalArgumentException("Negative amount");
    if (proofProvided) return BigDecimal.ZERO.setScale(SCALE);
    return orderAmount.multiply(RATE).setScale(SCALE, ROUNDING);
  }
}
