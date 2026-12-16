package com.grahlman.pso.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class SettingsTest {

  @Test
  void defaultsApplyWhenNoArgsGiven() {
    Settings s = Settings.fromArgs(new String[] {});
    assertThat(s.dimensions()).isEqualTo(Constants.DEFAULT_DIMENSIONS);
    assertThat(s.particles()).isEqualTo(Constants.DEFAULT_PARTICLES);
    assertThat(s.iterations()).isEqualTo(Constants.DEFAULT_ITERATIONS);
    assertThat(s.runs()).isEqualTo(Constants.DEFAULT_RUNS);
    assertThat(s.w()).isEqualTo(Constants.DEFAULT_W);
    assertThat(s.c1()).isEqualTo(Constants.DEFAULT_C1);
    assertThat(s.c2()).isEqualTo(Constants.DEFAULT_C2);
  }

  @Test
  void dimensionsFlagOverridesDefault() {
    Settings s = Settings.fromArgs(new String[] {"--dimensions", "25"});
    assertThat(s.dimensions()).isEqualTo(25);
  }

  @Test
  void dimensionsBelowMinimumThrows() {
    assertThatThrownBy(() -> Settings.fromArgs(new String[] {"--dimensions", "15"}))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("20");
  }

  @Test
  void dimensionsAboveMaximumThrows() {
    assertThatThrownBy(() -> Settings.fromArgs(new String[] {"--dimensions", "45"}))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("40");
  }

  @Test
  void unknownFlagThrows() {
    assertThatThrownBy(() -> Settings.fromArgs(new String[] {"--unknown-flag", "foo"}))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("--unknown-flag");
  }
}
