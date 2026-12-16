package com.grahlman.pso.model;

import static org.assertj.core.api.Assertions.assertThat;

import com.grahlman.pso.model.benchmark.RastriginFunction;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

class VelocityCalculatorTest {

  private final RastriginFunction fn = new RastriginFunction();
  private static final double LOWER = -5.12;
  private static final double UPPER = 5.12;

  @Test
  void pureInertiaMovesByWeightedVelocity() {
    // w=0.5, c1=0, c2=0 → new velocity = 0.5 * 2.0 = 1.0
    Particle p = new Particle(List.of(0.0), List.of(2.0), fn, LOWER, UPPER);
    Solution gBest = new Solution(List.of(0.0), 0.0);
    List<Double> v = VelocityCalculator.calculate(p, gBest, 0.5, 0.0, 0.0, new Random(0));
    assertThat(v.get(0)).isCloseTo(1.0, org.assertj.core.data.Offset.offset(1e-9));
  }

  @Test
  void cognitivePullsTowardPersonalBest() {
    // w=0, c1=1, c2=0, r1 fixed by seed — verify pull direction toward pBest
    Particle p = new Particle(List.of(0.0), List.of(0.0), fn, LOWER, UPPER);
    p.setPersonalBest(new Solution(List.of(3.0), 0.0));
    Solution gBest = new Solution(List.of(0.0), 0.0);
    List<Double> v = VelocityCalculator.calculate(p, gBest, 0.0, 1.0, 0.0, new Random(42));
    assertThat(v.get(0)).isGreaterThan(0.0); // must pull toward pBest at 3.0
  }

  @Test
  void socialPullsTowardGlobalBest() {
    // w=0, c1=0, c2=1, r2 fixed by seed — verify pull direction toward gBest
    Particle p = new Particle(List.of(0.0), List.of(0.0), fn, LOWER, UPPER);
    Solution gBest = new Solution(List.of(-2.0), 0.0);
    List<Double> v = VelocityCalculator.calculate(p, gBest, 0.0, 0.0, 1.0, new Random(42));
    assertThat(v.get(0)).isLessThan(0.0); // must pull toward gBest at -2.0
  }
}
