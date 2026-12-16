package com.grahlman.pso.model.benchmark;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

class AckleyFunctionTest {

  private final AckleyFunction fn = new AckleyFunction();

  @Test
  void atOriginFitnessIsNearZero() {
    List<Double> origin = List.of(0.0, 0.0);
    assertThat(fn.evaluate(origin)).isCloseTo(0.0, org.assertj.core.data.Offset.offset(1e-9));
  }

  @Test
  void atKnownNonZeroPositionFitnessIsPositive() {
    List<Double> pos = List.of(1.0, 1.0);
    assertThat(fn.evaluate(pos)).isGreaterThan(0.0);
  }

  @Test
  void atOriginWithThirtyDimensionsFitnessIsNearZero() {
    List<Double> origin = Collections.nCopies(30, 0.0);
    assertThat(fn.evaluate(origin)).isCloseTo(0.0, org.assertj.core.data.Offset.offset(1e-9));
  }
}
