package com.grahlman.pso.model;

import com.grahlman.pso.model.benchmark.BenchmarkFunction;
import java.util.ArrayList;
import java.util.List;

/**
 * A single particle in the swarm (preserved from original assignment).
 *
 * <p>Holds mutable position and velocity; delegates fitness evaluation to a {@link
 * BenchmarkFunction}.
 */
public final class Particle {

  private List<Double> position;
  private List<Double> velocity;
  private Solution personalBest;
  private final BenchmarkFunction fn;
  private final double lowerBound;
  private final double upperBound;

  public Particle(
      List<Double> position,
      List<Double> velocity,
      BenchmarkFunction fn,
      double lowerBound,
      double upperBound) {
    this.position = new ArrayList<>(position);
    this.velocity = new ArrayList<>(velocity);
    this.fn = fn;
    this.lowerBound = lowerBound;
    this.upperBound = upperBound;
    this.personalBest = new Solution(List.copyOf(this.position), fn.evaluate(this.position));
  }

  /** Advances position by velocity, clamping to bounds (preserved from original assignment). */
  public void updatePosition() {
    for (int i = 0; i < position.size(); i++) {
      double next = position.get(i) + velocity.get(i);
      position.set(i, Math.max(lowerBound, Math.min(upperBound, next)));
    }
  }

  public double fitness() {
    return fn.evaluate(position);
  }

  public List<Double> position() {
    return List.copyOf(position);
  }

  public List<Double> velocity() {
    return List.copyOf(velocity);
  }

  public Solution personalBest() {
    return personalBest;
  }

  public void setVelocity(List<Double> v) {
    velocity = new ArrayList<>(v);
  }

  public void setPersonalBest(Solution s) {
    personalBest = s;
  }
}
