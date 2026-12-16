package com.grahlman.pso.model;

import static org.assertj.core.api.Assertions.assertThat;

import com.grahlman.pso.model.benchmark.RastriginFunction;
import java.util.List;
import org.junit.jupiter.api.Test;

class ParticleTest {

  private final RastriginFunction fn = new RastriginFunction();
  private static final double LOWER = -5.12;
  private static final double UPPER = 5.12;

  @Test
  void storesPositionAndVelocity() {
    Particle p = new Particle(List.of(0.5), List.of(0.0), fn, LOWER, UPPER);
    assertThat(p.position()).containsExactly(0.5);
    assertThat(p.velocity()).containsExactly(0.0);
  }

  @Test
  void personalBestInitialisedToInitialPosition() {
    Particle p = new Particle(List.of(0.5), List.of(0.0), fn, LOWER, UPPER);
    assertThat(p.personalBest().position()).containsExactly(0.5);
  }

  @Test
  void updatePositionAdvancesByVelocity() {
    Particle p = new Particle(List.of(1.0), List.of(1.0), fn, LOWER, UPPER);
    p.updatePosition();
    assertThat(p.position()).containsExactly(2.0);
  }

  @Test
  void updatePositionClampsAtUpperBound() {
    Particle p = new Particle(List.of(5.0), List.of(1.0), fn, LOWER, UPPER);
    p.updatePosition();
    assertThat(p.position()).containsExactly(UPPER);
  }

  @Test
  void updatePositionClampsAtLowerBound() {
    Particle p = new Particle(List.of(-5.0), List.of(-1.0), fn, LOWER, UPPER);
    p.updatePosition();
    assertThat(p.position()).containsExactly(LOWER);
  }
}
