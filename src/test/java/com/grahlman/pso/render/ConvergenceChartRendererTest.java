package com.grahlman.pso.render;

import static org.assertj.core.api.Assertions.assertThat;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import javax.imageio.ImageIO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ConvergenceChartRendererTest {

  private final ConvergenceChartRenderer renderer = new ConvergenceChartRenderer();

  private List<List<Double>> twoRunsOfTenIterations() {
    return List.of(
        List.of(100.0, 90.0, 80.0, 75.0, 70.0, 65.0, 60.0, 55.0, 50.0, 45.0),
        List.of(95.0, 85.0, 78.0, 72.0, 68.0, 63.0, 58.0, 53.0, 48.0, 43.0));
  }

  @Test
  void renderReturnsNonNullImage() {
    BufferedImage img = renderer.render(twoRunsOfTenIterations(), 50.0, "Test Chart", 400, 200);
    assertThat(img).isNotNull();
  }

  @Test
  void renderProducesCorrectDimensions() {
    BufferedImage img = renderer.render(twoRunsOfTenIterations(), 50.0, "Test Chart", 400, 200);
    assertThat(img.getWidth()).isEqualTo(400);
    assertThat(img.getHeight()).isEqualTo(200);
  }

  @Test
  void writeToFileProducesReadableImageFile(@TempDir Path tempDir) throws IOException {
    BufferedImage img = renderer.render(twoRunsOfTenIterations(), 50.0, "Test Chart", 400, 200);
    Path out = tempDir.resolve("chart.png");
    renderer.writeToFile(img, out);
    assertThat(Files.exists(out)).isTrue();
    BufferedImage read = ImageIO.read(out.toFile());
    assertThat(read).isNotNull();
    assertThat(read.getWidth()).isEqualTo(400);
    assertThat(read.getHeight()).isEqualTo(200);
  }
}
