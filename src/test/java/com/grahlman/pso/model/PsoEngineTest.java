package com.grahlman.pso.model;

import static org.assertj.core.api.Assertions.assertThat;

import com.grahlman.pso.config.Settings;
import com.grahlman.pso.model.benchmark.RastriginFunction;
import java.util.List;
import org.junit.jupiter.api.Test;

class PsoEngineTest {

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
  void returnsHistoryOfCorrectLength() {
    PsoEngine engine = new PsoEngine(smallSettings(), fn);
    List<Double> history = engine.run(42L);
    assertThat(history).hasSize(10);
  }

  @Test
  void historyIsMonotonicallyNonIncreasing() {
    PsoEngine engine = new PsoEngine(smallSettings(), fn);
    List<Double> history = engine.run(7L);
    for (int i = 1; i < history.size(); i++) {
      assertThat(history.get(i)).isLessThanOrEqualTo(history.get(i - 1));
    }
  }

  @Test
  void sameSeedProducesSameHistory() {
    PsoEngine engine = new PsoEngine(smallSettings(), fn);
    assertThat(engine.run(1L)).isEqualTo(engine.run(1L));
  }
}
