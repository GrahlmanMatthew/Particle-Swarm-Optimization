package com.grahlman.pso;

import com.grahlman.pso.config.Settings;
import com.grahlman.pso.model.PsoEngine;
import com.grahlman.pso.model.RandomSearch;
import com.grahlman.pso.model.benchmark.AckleyFunction;
import com.grahlman.pso.model.benchmark.BenchmarkFunction;
import com.grahlman.pso.model.benchmark.RastriginFunction;
import com.grahlman.pso.render.ConvergenceChartRenderer;
import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Entry point — wires Settings → PSO/Random engines → ConvergenceChartRenderer → PNG output. */
public final class Main {

  private static final Logger LOG = LoggerFactory.getLogger(Main.class);
  private static final String VERSION = "0.1.0";

  public static void main(String[] args) {
    run(args);
  }

  /**
   * Runs the PSO against both benchmark functions and writes convergence charts.
   *
   * @param args CLI flags (see Settings.fromArgs); may include --output-dir
   */
  public static void run(String[] args) {
    LOG.info("Particle Swarm Optimization v{} starting", VERSION);

    String outputDir = extractOutputDir(args);
    String[] psoArgs = stripOutputDir(args);

    Settings settings = Settings.fromArgs(psoArgs);
    LOG.info(
        "Settings: D={}, particles={}, iterations={}, runs={}, w={}, c1={}, c2={}",
        settings.dimensions(),
        settings.particles(),
        settings.iterations(),
        settings.runs(),
        settings.w(),
        settings.c1(),
        settings.c2());

    runBenchmark(new RastriginFunction(), settings, outputDir);
    runBenchmark(new AckleyFunction(), settings, outputDir);

    LOG.info("Done. Charts written to {}", outputDir);
  }

  private static void runBenchmark(BenchmarkFunction fn, Settings settings, String outputDir) {
    LOG.info("Running benchmark: {}", fn.name());
    PsoEngine engine = new PsoEngine(settings, fn);
    List<List<Double>> histories = new ArrayList<>(settings.runs());

    for (int run = 0; run < settings.runs(); run++) {
      List<Double> history = engine.run(run);
      double best = history.get(history.size() - 1);
      LOG.info("  Run {}/{}: global best = {}", run + 1, settings.runs(), best);
      histories.add(history);
    }

    double randomBest = new RandomSearch(settings, fn).run(0L);
    LOG.info("  Random search best: {}", randomBest);

    writeChart(fn, settings, histories, randomBest, outputDir);
  }

  private static void writeChart(
      BenchmarkFunction fn,
      Settings settings,
      List<List<Double>> histories,
      double randomBest,
      String outputDir) {
    String title =
        fn.name()
            + " — PSO vs Random Search"
            + " (D="
            + settings.dimensions()
            + ", N="
            + settings.particles()
            + ", "
            + settings.iterations()
            + " iterations, "
            + settings.runs()
            + " runs)";

    ConvergenceChartRenderer renderer = new ConvergenceChartRenderer();
    BufferedImage chart = renderer.render(histories, randomBest, title, 1200, 600);
    Path out = Paths.get(outputDir, fn.name().toLowerCase() + "_convergence.png");
    try {
      Files.createDirectories(out.getParent());
    } catch (java.io.IOException e) {
      throw new java.io.UncheckedIOException("Cannot create output directory", e);
    }
    renderer.writeToFile(chart, out);
    LOG.info("  Chart written: {}", out);
  }

  /** Extracts --output-dir value from args, defaulting to "output". */
  private static String extractOutputDir(String[] args) {
    for (int i = 0; i < args.length - 1; i++) {
      if ("--output-dir".equals(args[i])) {
        return args[i + 1];
      }
    }
    return "output";
  }

  /** Returns args with --output-dir and its value removed. */
  private static String[] stripOutputDir(String[] args) {
    List<String> stripped = new ArrayList<>(Arrays.asList(args));
    int idx = stripped.indexOf("--output-dir");
    if (idx >= 0 && idx + 1 < stripped.size()) {
      stripped.remove(idx + 1);
      stripped.remove(idx);
    }
    return stripped.toArray(new String[0]);
  }

  private Main() {}
}
