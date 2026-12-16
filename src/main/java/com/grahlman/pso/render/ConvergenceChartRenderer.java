package com.grahlman.pso.render;

import com.grahlman.pso.palette.ChartPalette;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.ImageIO;

/**
 * Maps PSO convergence data to a PNG {@link BufferedImage}.
 *
 * <p>Does not write files or open windows; call {@link #writeToFile} separately.
 */
public final class ConvergenceChartRenderer {

  private static final int MARGIN_TOP = 50;
  private static final int MARGIN_LEFT = 85;
  private static final int MARGIN_RIGHT = 40;
  private static final int MARGIN_BOTTOM = 60;
  private static final int GRID_LINES = 5;
  private static final float[] DASH_PATTERN = {8f, 6f};

  /**
   * Renders a convergence chart.
   *
   * @param runHistories per-run global best fitness per iteration; each inner list has length ==
   *     iterations
   * @param randomSearchBest best fitness found by random search (drawn as horizontal reference)
   * @param title chart title displayed at the top
   * @param width image width in pixels
   * @param height image height in pixels
   * @return rendered {@code BufferedImage} of type {@code TYPE_INT_RGB}
   */
  public BufferedImage render(
      List<List<Double>> runHistories,
      double randomSearchBest,
      String title,
      int width,
      int height) {
    BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
    Graphics2D g = setupGraphics(image);
    int[] plot = plotBounds(width, height);
    double[] dataRange = dataRange(runHistories, randomSearchBest);

    drawGrid(g, plot);
    drawAxes(g, plot);
    drawRunLines(g, runHistories, plot, dataRange);
    drawAverageLine(g, averageHistory(runHistories), plot, dataRange);
    drawRandomSearchLine(g, randomSearchBest, plot, dataRange);
    drawAxisLabels(g, plot, dataRange, iterationCount(runHistories));
    drawAxisNames(g, plot, width, height);
    drawTitle(g, title, width);
    drawLegend(g, plot);

    g.dispose();
    return image;
  }

  /** Writes {@code image} to {@code path} as PNG. */
  public void writeToFile(BufferedImage image, Path path) {
    try {
      ImageIO.write(image, "PNG", path.toFile());
    } catch (IOException e) {
      throw new UncheckedIOException("Failed to write chart to: " + path, e);
    }
  }

  // ── private helpers ──────────────────────────────────────────────────────

  private Graphics2D setupGraphics(BufferedImage image) {
    Graphics2D g = image.createGraphics();
    g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    g.setRenderingHint(
        RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
    g.setColor(ChartPalette.BACKGROUND);
    g.fillRect(0, 0, image.getWidth(), image.getHeight());
    return g;
  }

  /** Returns {left, top, right, bottom} of the plot area. */
  private int[] plotBounds(int width, int height) {
    return new int[] {MARGIN_LEFT, MARGIN_TOP, width - MARGIN_RIGHT, height - MARGIN_BOTTOM};
  }

  /** Returns {min, max} across all run histories and the random search value, with 5% padding. */
  private double[] dataRange(List<List<Double>> runHistories, double randomSearchBest) {
    double min = randomSearchBest;
    double max = randomSearchBest;
    for (List<Double> history : runHistories) {
      for (double v : history) {
        if (v < min) {
          min = v;
        }
        if (v > max) {
          max = v;
        }
      }
    }
    double padding = (max - min) * 0.05;
    return new double[] {Math.max(0.0, min - padding), max + padding};
  }

  private int iterationCount(List<List<Double>> runHistories) {
    return runHistories.isEmpty() ? 0 : runHistories.get(0).size();
  }

  private void drawGrid(Graphics2D g, int[] p) {
    g.setColor(ChartPalette.GRID_LINE);
    g.setStroke(
        new BasicStroke(1f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 0, DASH_PATTERN, 0));
    int plotH = p[3] - p[1];
    for (int i = 0; i <= GRID_LINES; i++) {
      int y = p[3] - (int) (i * plotH / (double) GRID_LINES);
      g.drawLine(p[0], y, p[2], y);
    }
    g.setStroke(new BasicStroke(1f));
  }

  private void drawAxes(Graphics2D g, int[] p) {
    g.setColor(ChartPalette.AXES_AND_TEXT);
    g.setStroke(new BasicStroke(1.5f));
    g.drawLine(p[0], p[1], p[0], p[3]);
    g.drawLine(p[0], p[3], p[2], p[3]);
    g.setStroke(new BasicStroke(1f));
  }

  private void drawRunLines(Graphics2D g, List<List<Double>> histories, int[] p, double[] range) {
    Color runColor =
        new Color(
            ChartPalette.RUN_LINE.getRed(),
            ChartPalette.RUN_LINE.getGreen(),
            ChartPalette.RUN_LINE.getBlue(),
            100);
    g.setColor(runColor);
    g.setStroke(new BasicStroke(1f));
    for (List<Double> history : histories) {
      drawPolyline(g, history, p, range);
    }
  }

  private void drawAverageLine(Graphics2D g, List<Double> average, int[] p, double[] range) {
    g.setColor(ChartPalette.AVERAGE_LINE);
    g.setStroke(new BasicStroke(2.5f));
    drawPolyline(g, average, p, range);
    g.setStroke(new BasicStroke(1f));
  }

  private void drawPolyline(Graphics2D g, List<Double> values, int[] p, double[] range) {
    if (values.isEmpty()) {
      return;
    }
    int n = values.size();
    int plotW = p[2] - p[0];
    int plotH = p[3] - p[1];
    double span = range[1] - range[0];
    if (span == 0) {
      span = 1;
    }
    int[] xs = new int[n];
    int[] ys = new int[n];
    for (int i = 0; i < n; i++) {
      xs[i] = p[0] + (int) (i * plotW / (double) (n - 1 == 0 ? 1 : n - 1));
      ys[i] = p[3] - (int) ((values.get(i) - range[0]) / span * plotH);
      ys[i] = Math.max(p[1], Math.min(p[3], ys[i]));
    }
    g.drawPolyline(xs, ys, n);
  }

  private void drawRandomSearchLine(Graphics2D g, double value, int[] p, double[] range) {
    g.setColor(ChartPalette.RANDOM_SEARCH_LINE);
    g.setStroke(
        new BasicStroke(2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 0, DASH_PATTERN, 0));
    int plotH = p[3] - p[1];
    double span = range[1] - range[0];
    if (span == 0) {
      span = 1;
    }
    int y = p[3] - (int) ((value - range[0]) / span * plotH);
    y = Math.max(p[1], Math.min(p[3], y));
    g.drawLine(p[0], y, p[2], y);
    g.setStroke(new BasicStroke(1f));
  }

  private void drawAxisLabels(Graphics2D g, int[] p, double[] range, int iterations) {
    g.setColor(ChartPalette.AXES_AND_TEXT);
    g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
    int plotW = p[2] - p[0];
    int plotH = p[3] - p[1];
    for (int i = 0; i <= 5; i++) {
      int iter = (int) (i * iterations / 5.0);
      int x = p[0] + (int) (i * plotW / 5.0);
      g.drawLine(x, p[3], x, p[3] + 4);
      String label = String.valueOf(iter);
      int lw = g.getFontMetrics().stringWidth(label);
      g.drawString(label, x - lw / 2, p[3] + 16);
    }
    double span = range[1] - range[0];
    for (int i = 0; i <= GRID_LINES; i++) {
      double val = range[0] + span * i / GRID_LINES;
      int y = p[3] - (int) (i * plotH / (double) GRID_LINES);
      g.drawLine(p[0] - 4, y, p[0], y);
      String label = String.format("%.1f", val);
      int lw = g.getFontMetrics().stringWidth(label);
      g.drawString(label, p[0] - lw - 7, y + 4);
    }
  }

  private void drawAxisNames(Graphics2D g, int[] p, int width, int height) {
    g.setColor(ChartPalette.AXES_AND_TEXT);
    g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
    String xName = "Iteration";
    int xw = g.getFontMetrics().stringWidth(xName);
    g.drawString(xName, (p[0] + p[2] - xw) / 2, height - 10);
    AffineTransform orig = g.getTransform();
    int midY = (p[1] + p[3]) / 2;
    g.rotate(-Math.PI / 2, 15, midY);
    String yName = "Global Best Fitness";
    int yw = g.getFontMetrics().stringWidth(yName);
    g.drawString(yName, 15 - yw / 2, midY + 4);
    g.setTransform(orig);
  }

  private void drawTitle(Graphics2D g, String title, int width) {
    g.setColor(ChartPalette.AXES_AND_TEXT);
    g.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
    int tw = g.getFontMetrics().stringWidth(title);
    g.drawString(title, (width - tw) / 2, 30);
  }

  private void drawLegend(Graphics2D g, int[] p) {
    int lx = p[2] - 170;
    int ly = p[3] - 90;
    int lw = 160;
    int lh = 80;
    g.setColor(new Color(30, 30, 46, 200));
    g.fillRoundRect(lx, ly, lw, lh, 8, 8);
    g.setColor(ChartPalette.GRID_LINE);
    g.drawRoundRect(lx, ly, lw, lh, 8, 8);
    g.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 11));
    drawLegendEntry(g, lx + 10, ly + 22, ChartPalette.RUN_LINE, false, "PSO runs");
    drawLegendEntry(g, lx + 10, ly + 46, ChartPalette.AVERAGE_LINE, false, "PSO average");
    drawLegendEntry(
        g, lx + 10, ly + 70, ChartPalette.RANDOM_SEARCH_LINE, true, "Random search mean");
  }

  private void drawLegendEntry(
      Graphics2D g, int x, int y, Color color, boolean dashed, String label) {
    g.setColor(color);
    if (dashed) {
      g.setStroke(
          new BasicStroke(2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 0, DASH_PATTERN, 0));
    } else {
      g.setStroke(new BasicStroke(2f));
    }
    g.drawLine(x, y - 4, x + 24, y - 4);
    g.setStroke(new BasicStroke(1f));
    g.setColor(ChartPalette.AXES_AND_TEXT);
    g.drawString(label, x + 30, y);
  }

  private List<Double> averageHistory(List<List<Double>> runHistories) {
    if (runHistories.isEmpty()) {
      return List.of();
    }
    int n = runHistories.get(0).size();
    List<Double> avg = new ArrayList<>(n);
    for (int i = 0; i < n; i++) {
      double sum = 0.0;
      for (List<Double> h : runHistories) {
        sum += h.get(i);
      }
      avg.add(sum / runHistories.size());
    }
    return avg;
  }
}
