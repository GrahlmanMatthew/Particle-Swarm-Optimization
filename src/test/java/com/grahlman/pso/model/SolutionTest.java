package com.grahlman.pso.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

class SolutionTest {

  @Test
  void storesPositionAndFitness() {
    List<Double> pos = List.of(1.0, 2.0);
    Solution s = new Solution(pos, 5.0);
    assertThat(s.position()).containsExactly(1.0, 2.0);
    assertThat(s.fitness()).isEqualTo(5.0);
  }
}
