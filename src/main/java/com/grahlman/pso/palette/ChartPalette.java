package com.grahlman.pso.palette;

import java.awt.Color;

/** Named colour constants for convergence charts — "Dark Galaxy" palette. */
public final class ChartPalette {

  /** Deep charcoal purple — chart background. */
  public static final Color BACKGROUND = Color.decode("#1E1E2E");

  /** Soft sky blue — individual PSO run lines. */
  public static final Color RUN_LINE = Color.decode("#89B4FA");

  /** Lilac/mauve — PSO per-iteration average line. */
  public static final Color AVERAGE_LINE = Color.decode("#CBA6F7");

  /** Coral pink — random search reference line. */
  public static final Color RANDOM_SEARCH_LINE = Color.decode("#F38BA8");

  /** Pale lavender — axes, tick labels, legend text. */
  public static final Color AXES_AND_TEXT = Color.decode("#CDD6F4");

  /** Muted dark — faint horizontal grid lines. */
  public static final Color GRID_LINE = Color.decode("#313244");

  private ChartPalette() {}
}
