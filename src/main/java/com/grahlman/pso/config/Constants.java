package com.grahlman.pso.config;

/** Fixed values that never change at runtime. */
public final class Constants {

  // Rastrigin benchmark
  public static final double RASTRIGIN_A = 10.0;
  public static final double RASTRIGIN_LOWER = -5.12;
  public static final double RASTRIGIN_UPPER = 5.12;

  // Ackley benchmark
  public static final double ACKLEY_A = 20.0;
  public static final double ACKLEY_B = 0.2;
  public static final double ACKLEY_C = 2 * Math.PI;
  public static final double ACKLEY_LOWER = -32.768;
  public static final double ACKLEY_UPPER = 32.768;

  // Default PSO parameters
  public static final int DEFAULT_DIMENSIONS = 30;
  public static final int DEFAULT_PARTICLES = 30;
  public static final int DEFAULT_ITERATIONS = 1000;
  public static final int DEFAULT_RUNS = 5;
  public static final double DEFAULT_W = 0.729;
  public static final double DEFAULT_C1 = 1.496;
  public static final double DEFAULT_C2 = 1.496;

  // Dimension constraints
  public static final int MIN_DIMENSIONS = 20;
  public static final int MAX_DIMENSIONS = 40;

  // Chart output dimensions
  public static final int CHART_WIDTH = 1200;
  public static final int CHART_HEIGHT = 600;

  private Constants() {}
}
