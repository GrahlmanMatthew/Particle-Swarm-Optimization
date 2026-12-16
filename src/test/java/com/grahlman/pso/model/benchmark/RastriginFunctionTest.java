package com.grahlman.pso.model.benchmark;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class RastriginFunctionTest {

  private final RastriginFunction fn = new RastriginFunction();

  @Test
  void atOriginFitnessIsZero() {
    List<Double> origin = List.of(0.0, 0.0);
    assertThat(fn.evaluate(origin)).isEqualTo(0.0);
  }

  @Test
  void atKnownPositionMatchesFormula() {
    // f([1,1]) = 10*2 + (1 - 10*cos(2π)) + (1 - 10*cos(2π)) = 20 + 1 - 10 + 1 - 10 = 2
    List<Double> pos = List.of(1.0, 1.0);
    assertThat(fn.evaluate(pos)).isCloseTo(2.0, org.assertj.core.data.Offset.offset(1e-9));
  }

  @Test
  void atOriginWithHigherDimensionFitnessIsZero() {
    List<Double> origin = Collections.nCopies(5, 0.0);
    assertThat(fn.evaluate(origin)).isEqualTo(0.0);
  }
}
