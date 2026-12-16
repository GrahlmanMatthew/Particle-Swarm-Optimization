package com.grahlman.pso.model;

import static org.assertj.core.api.Assertions.assertThat;

import com.grahlman.pso.model.benchmark.RastriginFunction;
import java.util.Random;
import org.junit.jupiter.api.Test;

class SwarmTest {

  private final RastriginFunction fn = new RastriginFunction();

  @Test
  void initialisesCorrectNumberOfParticles() {
    Swarm swarm = new Swarm(10, 5, fn, new Random(0));
    assertThat(swarm.particles()).hasSize(10);
  }

  @Test
  void allParticlePositionsAreWithinBounds() {
    Swarm swarm = new Swarm(20, 5, fn, new Random(1));
    for (Particle p : swarm.particles()) {
      for (double coord : p.position()) {
        assertThat(coord).isBetween(fn.lowerBound(), fn.upperBound());
      }
    }
  }

  @Test
  void sameSeedProducesIdenticalParticlePositions() {
    Swarm s1 = new Swarm(5, 3, fn, new Random(99));
    Swarm s2 = new Swarm(5, 3, fn, new Random(99));
    for (int i = 0; i < 5; i++) {
      assertThat(s1.particles().get(i).position()).isEqualTo(s2.particles().get(i).position());
    }
  }
}
