package com.andreipurcaru;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class TriangleServiceTest {
  private final TriangleService triangleService = new TriangleService();

  @ParameterizedTest
  @CsvSource({
      "3, 3, 3, EQUILATERAL",
      "3, 3, 4, ISOSCELES",
      "3, 4, 3, ISOSCELES",
      "4, 3, 3, ISOSCELES",
      "3, 4, 5, SCALENE"
  })
  void classifiesTriangle(int sideA, int sideB, int sideC, TriangleType expected) {
    assertThat(triangleService.classifyTriangle(new Triangle(sideA, sideB, sideC)))
        .isEqualTo(expected);
  }

  @Test
  void parsesThreeIntegerArguments() {
    Triangle triangle = triangleService.parseTriangleFrom(new String[]{"3", "4", "5"});

    assertThat(List.of(triangle.sideA(), triangle.sideB(), triangle.sideC()))
        .containsExactlyInAnyOrder(3, 4, 5);
  }

  @Test
  void rejectsNonIntegerArgumentWhenCountIsCorrect() {
    assertThatThrownBy(() -> triangleService.parseTriangleFrom(new String[]{"3", "x", "5"}))
        .isInstanceOf(NumberFormatException.class);
  }

  @ParameterizedTest
  @MethodSource("wrongArgumentCounts")
  void rejectsWrongArgumentCountBeforeParsing(List<String> args) {
    assertThatThrownBy(() -> triangleService.parseTriangleFrom(args.toArray(String[]::new)))
        .isExactlyInstanceOf(IllegalArgumentException.class);
  }

  private static Stream<List<String>> wrongArgumentCounts() {
    return Stream.of(
        List.of("3", "x"),
        List.of("3", "4", "5", "6")
    );
  }
}
