package com.rickenbazolo.refund.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public final class RefundWithholding {

  private static final BigDecimal WITHHOLDING_RATE = new BigDecimal("0.10");
  private static final int AMOUNT_SCALE = 2;

  private RefundWithholding() {}

  public static BigDecimal compute(Order order) {
    Objects.requireNonNull(order);
    if (order.proofAvailable()) {
      return BigDecimal.ZERO.setScale(AMOUNT_SCALE);
    }
    return order.totalAmount().multiply(WITHHOLDING_RATE).setScale(AMOUNT_SCALE, RoundingMode.HALF_UP);
  }
}
