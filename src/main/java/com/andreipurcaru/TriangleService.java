package com.andreipurcaru;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Arrays;
import java.util.List;

import static com.andreipurcaru.TriangleType.EQUILATERAL;
import static com.andreipurcaru.TriangleType.ISOSCELES;
import static com.andreipurcaru.TriangleType.SCALENE;

public final class TriangleService {
  private static final Logger LOG = LoggerFactory.getLogger(TriangleService.class);

  public Triangle parseTriangleFrom(String[] args) {
    try {
      List<Integer> parsedInts = Arrays.stream(args).map(Integer::parseInt).toList();
      return convertFromList(parsedInts);
    } catch (NumberFormatException e) {
      LOG.error("Unable to parse value in {}. Please check all values provided are valid integers.",
          Arrays.toString(args));
      throw e;
    }
  }

  private Triangle convertFromList(List<Integer> sideLengths) {
    if (sideLengths.size() != 3) {
      LOG.error("Incorrect amount of values provided: {}. Please provide exactly 3 values.", sideLengths);
      throw new IllegalArgumentException("Incorrect amount of values provided");
    }

    Triangle triangle = new Triangle(sideLengths.get(0), sideLengths.get(1), sideLengths.get(2));

    LOG.info("Will be using {}, {} and {} as the lengths of the sides of the triangle.",
        triangle.sideA(),
        triangle.sideB(),
        triangle.sideC()
    );
    return triangle;
  }

  public TriangleType classifyTriangle(Triangle triangle) {
    // First instinct would be to check sideB = sideC, but we know that from the first check
    // so this is sufficient
    if (triangle.sideA() == triangle.sideB() && triangle.sideA() == triangle.sideC()) {
      return EQUILATERAL;
    }

    if (triangle.sideA() == triangle.sideB()
        || triangle.sideA() == triangle.sideC()
        || triangle.sideB() == triangle.sideC()) {
      return ISOSCELES;
    }

    return SCALENE;
  }
}
