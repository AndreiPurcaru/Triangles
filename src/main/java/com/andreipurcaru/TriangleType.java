package com.andreipurcaru;

import java.util.Locale;

public enum TriangleType {
  EQUILATERAL,
  ISOSCELES,
  SCALENE;

  public String toCamelCase() {
    String stringUppercase = this.toString();
    return stringUppercase.charAt(0) + stringUppercase.substring(1).toLowerCase(Locale.ROOT);
  }
}
