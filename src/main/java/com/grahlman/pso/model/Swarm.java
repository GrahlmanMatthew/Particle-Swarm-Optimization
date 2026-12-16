package com.grahlman.pso.model;

import com.grahlman.pso.model.benchmark.BenchmarkFunction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

/**
 * A collection of particles initialised at random positions (preserved from original assignment).
 */
public final class Swarm {

  private final List<Particle> particles;

  public Swarm(int numParticles, int dimensions, BenchmarkFunction fn, Random random) {
    double lower = fn.lowerBound();
    double upper = fn.upperBound();
    List<Double> zeroVelocity = Collections.nCopies(dimensions, 0.0);

    particles = new ArrayList<>(numParticles);
    for (int i = 0; i < numParticles; i++) {
      List<Double> position = new ArrayList<>(dimensions);
      for (int j = 0; j < dimensions; j++) {
        position.add(lower + (upper - lower) * random.nextDouble());
      }
      particles.add(new Particle(position, zeroVelocity, fn, lower, upper));
    }
  }

  public List<Particle> particles() {
    return Collections.unmodifiableList(particles);
  }
}
