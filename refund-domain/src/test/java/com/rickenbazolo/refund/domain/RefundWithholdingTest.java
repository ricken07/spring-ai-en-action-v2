package com.rickenbazolo.refund.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class RefundWithholdingTest {

  @ParameterizedTest
  @CsvSource({
    "100.00, 10.00",
    "0, 0.00",
    "33.33, 3.33",
    "0.05, 0.01",
    "0.04, 0.00",
    "19.99, 2.00",
    "12.345, 1.23",
    "12.350, 1.24"
  })
  void shouldWithholdTenPercentWithoutProof(String amount, String expected) {
    BigDecimal result = RefundWithholding.compute(new BigDecimal(amount), false);

    assertEquals(new BigDecimal(expected), result);
  }

  @ParameterizedTest
  @CsvSource({"100.00", "0", "33.33"})
  void shouldWithholdNothingWithProof(String amount) {
    BigDecimal result = RefundWithholding.compute(new BigDecimal(amount), true);

    assertEquals(new BigDecimal("0.00"), result);
  }

  @Test
  void shouldRejectNullAmount() {
    assertThrows(NullPointerException.class, () -> RefundWithholding.compute(null, false));
  }

  @Test
  void shouldRejectNegativeAmount() {
    assertThrows(
        IllegalArgumentException.class,
        () -> RefundWithholding.compute(new BigDecimal("-1"), false));
  }
}
