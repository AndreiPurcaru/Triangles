package com.andreipurcaru;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class Main {
  private static final Logger LOG = LoggerFactory.getLogger(Main.class);

  static void main(String[] args) {
    TriangleService triangleService = new TriangleService();

    Triangle parsedTriangle = triangleService.parseTriangleFrom(args);
    TriangleType triangleType = triangleService.classifyTriangle(parsedTriangle);

    LOG.info("Found the type of the triangle with sides {}, {} and {}:",
        parsedTriangle.sideA(), parsedTriangle.sideB(), parsedTriangle.sideC());
    LOG.info("{}", triangleType.toCamelCase());
  }


}
