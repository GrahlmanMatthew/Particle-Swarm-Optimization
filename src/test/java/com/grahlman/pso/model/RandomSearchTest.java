package com.grahlman.pso.model;

import static org.assertj.core.api.Assertions.assertThat;

import com.grahlman.pso.config.Settings;
import com.grahlman.pso.model.benchmark.RastriginFunction;
import org.junit.jupiter.api.Test;

class RandomSearchTest {

  private final RastriginFunction fn = new RastriginFunction();

  private Settings smallSettings() {
    return Settings.fromArgs(
        new String[] {
          "--dimensions", "20",
          "--particles", "5",
          "--iterations", "10",
          "--runs", "1"
        });
  }

  @Test
  void returnsBestFitnessAsFiniteDouble() {
    RandomSearch rs = new RandomSearch(smallSettings(), fn);
    double best = rs.run(0L);
    assertThat(best).isFinite().isGreaterThanOrEqualTo(0.0);
  }

  @Test
  void singleIterationReturnsFiniteDouble() {
    Settings s =
        Settings.fromArgs(
            new String[] {
              "--dimensions", "20",
              "--particles", "5",
              "--iterations", "1",
              "--runs", "1"
            });
    RandomSearch rs = new RandomSearch(s, fn);
    assertThat(rs.run(0L)).isFinite();
  }
}
