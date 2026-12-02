package com.andreipurcaru;

public record Triangle(int sideA, int sideB, int sideC) {
  public Triangle {
    if (sideA <= 0 || sideB <= 0 || sideC <= 0) {
      throw new IllegalArgumentException("Side lengths must be positive");
    }

    if ((long) sideA + sideB <= sideC
        || (long) sideA + sideC <= sideB
        || (long) sideB + sideC <= sideA) {
      throw new IllegalArgumentException("Side lengths must form a triangle");
    }
  }
}

