package com.andreipurcaru;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TriangleTest {
  @ParameterizedTest
  @CsvSource({
      "0, 3, 3",
      "3, -1, 3",
      "3, 3, 0",
      "1, 2, 3",
      "1, 4, 2",
      "4, 1, 2"
  })
  void rejectsInvalidSideLengths(int sideA, int sideB, int sideC) {
    assertThatThrownBy(() -> new Triangle(sideA, sideB, sideC))
        .isInstanceOf(IllegalArgumentException.class);
  }

  @Test
  void acceptsLargeValidSideLengthsWithoutOverflow() {
    int side = Integer.MAX_VALUE;
    assertThatCode(() -> new Triangle(side, side, side)).doesNotThrowAnyException();
  }
}
