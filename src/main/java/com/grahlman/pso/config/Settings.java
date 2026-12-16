package com.grahlman.pso.config;

/** Tunable PSO parameters, overridable via CLI flags. */
public record Settings(
    int dimensions, int particles, int iterations, int runs, double w, double c1, double c2) {

  public Settings {
    if (dimensions < Constants.MIN_DIMENSIONS || dimensions > Constants.MAX_DIMENSIONS) {
      throw new IllegalArgumentException(
          "Dimensions must be between "
              + Constants.MIN_DIMENSIONS
              + " and "
              + Constants.MAX_DIMENSIONS
              + ", got: "
              + dimensions);
    }
  }

  /** Parses CLI args of the form {@code --flag value}. Unknown flags throw. */
  public static Settings fromArgs(String[] args) {
    int dimensions = Constants.DEFAULT_DIMENSIONS;
    int particles = Constants.DEFAULT_PARTICLES;
    int iterations = Constants.DEFAULT_ITERATIONS;
    int runs = Constants.DEFAULT_RUNS;
    double w = Constants.DEFAULT_W;
    double c1 = Constants.DEFAULT_C1;
    double c2 = Constants.DEFAULT_C2;

    for (int i = 0; i < args.length - 1; i += 2) {
      String flag = args[i];
      String value = args[i + 1];
      switch (flag) {
        case "--dimensions" -> dimensions = Integer.parseInt(value);
        case "--particles" -> particles = Integer.parseInt(value);
        case "--iterations" -> iterations = Integer.parseInt(value);
        case "--runs" -> runs = Integer.parseInt(value);
        case "--w" -> w = Double.parseDouble(value);
        case "--c1" -> c1 = Double.parseDouble(value);
        case "--c2" -> c2 = Double.parseDouble(value);
        default ->
            throw new IllegalArgumentException(
                "Unknown flag: "
                    + flag
                    + ". Valid flags: --dimensions, --particles,"
                    + " --iterations, --runs, --w, --c1, --c2");
      }
    }

    return new Settings(dimensions, particles, iterations, runs, w, c1, c2);
  }
}
