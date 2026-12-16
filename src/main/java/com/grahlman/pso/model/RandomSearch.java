package com.grahlman.pso.model;

import com.grahlman.pso.config.Settings;
import com.grahlman.pso.model.benchmark.BenchmarkFunction;
import java.util.Random;

/**
 * Uniform random search baseline (preserved from original assignment).
 *
 * <p>Each iteration creates a fresh swarm and records the best fitness seen across all particles.
 */
public final class RandomSearch {

  private final Settings settings;
  private final BenchmarkFunction fn;

  public RandomSearch(Settings settings, BenchmarkFunction fn) {
    this.settings = settings;
    this.fn = fn;
  }

  /**
   * Runs random search and returns the best fitness found.
   *
   * @param seed random seed for reproducible results
   * @return best fitness observed across all iterations and particles
   */
  public double run(long seed) {
    Random random = new Random(seed);
    double best = Double.MAX_VALUE;
    for (int i = 0; i < settings.iterations(); i++) {
      Swarm swarm = new Swarm(settings.particles(), settings.dimensions(), fn, random);
      for (Particle p : swarm.particles()) {
        double fitness = p.fitness();
        if (fitness < best) {
          best = fitness;
        }
      }
    }
    return best;
  }
}
