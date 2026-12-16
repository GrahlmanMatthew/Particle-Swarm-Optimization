package com.grahlman.pso.model.benchmark;

import com.grahlman.pso.config.Constants;
import java.util.List;

/**
 * Ackley benchmark function.
 *
 * <p>{@code f(x) = −a·exp(−b·√(Σxᵢ²/D)) − exp(Σcos(c·xᵢ)/D) + a + e}, global minimum 0.0 at origin.
 */
public final class AckleyFunction implements BenchmarkFunction {

  @Override
  public double evaluate(List<Double> position) {
    int d = position.size();
    double sumSq = 0.0;
    double sumCos = 0.0;
    for (double x : position) {
      sumSq += x * x;
      sumCos += Math.cos(Constants.ACKLEY_C * x);
    }
    return -Constants.ACKLEY_A * Math.exp(-Constants.ACKLEY_B * Math.sqrt(sumSq / d))
        - Math.exp(sumCos / d)
        + Constants.ACKLEY_A
        + Math.E;
  }

  @Override
  public double lowerBound() {
    return Constants.ACKLEY_LOWER;
  }

  @Override
  public double upperBound() {
    return Constants.ACKLEY_UPPER;
  }

  @Override
  public String name() {
    return "Ackley";
  }
}
