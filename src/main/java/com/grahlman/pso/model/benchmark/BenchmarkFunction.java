package com.grahlman.pso.model.benchmark;

import java.util.List;

/** A fitness function that evaluates a position vector and returns a scalar fitness value. */
public interface BenchmarkFunction {

  /**
   * Evaluates the fitness of {@code position}.
   *
   * @param position coordinate vector of length D
   * @return scalar fitness; lower is better; global minimum is 0.0
   */
  double evaluate(List<Double> position);

  /** Lower bound of the standard search domain for this function. */
  double lowerBound();

  /** Upper bound of the standard search domain for this function. */
  double upperBound();

  /** Human-readable name used in chart titles and log messages. */
  String name();
}
