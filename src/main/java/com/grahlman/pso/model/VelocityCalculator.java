package com.grahlman.pso.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Stateless vanilla PSO velocity update (preserved from original assignment).
 *
 * <p>{@code v(t+1) = w·v(t) + c1·r1·(pBest − x) + c2·r2·(gBest − x)}
 */
public final class VelocityCalculator {

  private VelocityCalculator() {}

  /**
   * Returns a new velocity vector for {@code particle}.
   *
   * @param particle the particle whose velocity is updated
   * @param globalBest current global best solution
   * @param w inertia weight
   * @param c1 cognitive acceleration coefficient
   * @param c2 social acceleration coefficient
   * @param random seeded random source for stochastic components
   * @return new velocity vector of the same length as the particle's position
   */
  public static List<Double> calculate(
      Particle particle, Solution globalBest, double w, double c1, double c2, Random random) {
    List<Double> pos = particle.position();
    List<Double> vel = particle.velocity();
    List<Double> pBest = particle.personalBest().position();
    List<Double> gBest = globalBest.position();

    List<Double> newVelocity = new ArrayList<>(pos.size());
    for (int i = 0; i < pos.size(); i++) {
      double inertia = w * vel.get(i);
      double cognitive = c1 * random.nextDouble() * (pBest.get(i) - pos.get(i));
      double social = c2 * random.nextDouble() * (gBest.get(i) - pos.get(i));
      newVelocity.add(inertia + cognitive + social);
    }
    return newVelocity;
  }
}
