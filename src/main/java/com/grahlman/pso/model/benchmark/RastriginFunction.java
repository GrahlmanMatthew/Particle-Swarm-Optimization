package com.grahlman.pso.model.benchmark;

import com.grahlman.pso.config.Constants;
import java.util.List;

/**
 * Rastrigin benchmark function (preserved from original assignment).
 *
 * <p>{@code f(x) = A*D + Σ[xᵢ² − A*cos(2π*xᵢ)]}, global minimum 0.0 at origin.
 */
public final class RastriginFunction implements BenchmarkFunction {

  @Override
  public double evaluate(List<Double> position) {
    int d = position.size();
    double fitness = Constants.RASTRIGIN_A * d;
    for (double x : position) {
      fitness += x * x - Constants.RASTRIGIN_A * Math.cos(2 * Math.PI * x);
    }
    return fitness;
  }

  @Override
  public double lowerBound() {
    return Constants.RASTRIGIN_LOWER;
  }

  @Override
  public double upperBound() {
    return Constants.RASTRIGIN_UPPER;
  }

  @Override
  public String name() {
    return "Rastrigin";
  }
}
