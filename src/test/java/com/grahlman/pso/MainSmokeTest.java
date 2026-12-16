package com.grahlman.pso;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class MainSmokeTest {

  @Test
  void runsWithTinyParametersAndWritesBothCharts(@TempDir Path tempDir) throws IOException {
    String[] args = {
      "--dimensions", "20",
      "--particles", "5",
      "--iterations", "10",
      "--runs", "2",
      "--output-dir", tempDir.toString()
    };
    Main.run(args);
    assertThat(Files.exists(tempDir.resolve("rastrigin_convergence.png"))).isTrue();
    assertThat(Files.exists(tempDir.resolve("ackley_convergence.png"))).isTrue();
  }
}
