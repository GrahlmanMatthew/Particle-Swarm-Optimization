package com.grahlman.pso.model;

import com.grahlman.pso.config.Settings;
import com.grahlman.pso.model.benchmark.BenchmarkFunction;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

/**
 * Synchronous PSO loop with global-best topology (preserved from original assignment).
 *
 * <p>Returns the global best fitness recorded after each iteration.
 */
public final class PsoEngine {

  private final Settings settings;
  private final BenchmarkFunction fn;

  public PsoEngine(Settings settings, BenchmarkFunction fn) {
    this.settings = settings;
    this.fn = fn;
  }

  /**
   * Runs one complete PSO optimisation with the given seed.
   *
   * @param seed random seed for reproducible results
   * @return convergence history — global best fitness after each iteration; size == iterations
   */
  public List<Double> run(long seed) {
    Random random = new Random(seed);
    Swarm swarm = new Swarm(settings.particles(), settings.dimensions(), fn, random);
    Solution globalBest = initialGlobalBest(swarm);
    List<Double> history = new ArrayList<>(settings.iterations());

    for (int iter = 0; iter < settings.iterations(); iter++) {
      globalBest = updateBests(swarm, globalBest);
      updateVelocitiesAndPositions(swarm, globalBest, random);
      history.add(globalBest.fitness());
    }
    return history;
  }

  private Solution initialGlobalBest(Swarm swarm) {
    return swarm.particles().stream()
        .map(p -> new Solution(p.position(), p.fitness()))
        .min(Comparator.comparingDouble(Solution::fitness))
        .orElseThrow();
  }

  private Solution updateBests(Swarm swarm, Solution currentGlobalBest) {
    Solution globalBest = currentGlobalBest;
    for (Particle p : swarm.particles()) {
      double fitness = p.fitness();
      if (fitness < p.personalBest().fitness()) {
        p.setPersonalBest(new Solution(p.position(), fitness));
      }
      if (fitness < globalBest.fitness()) {
        globalBest = new Solution(p.position(), fitness);
      }
    }
    return globalBest;
  }

  private void updateVelocitiesAndPositions(Swarm swarm, Solution globalBest, Random random) {
    for (Particle p : swarm.particles()) {
      List<Double> newVelocity =
          VelocityCalculator.calculate(
              p, globalBest, settings.w(), settings.c1(), settings.c2(), random);
      p.setVelocity(newVelocity);
      p.updatePosition();
    }
  }
}
