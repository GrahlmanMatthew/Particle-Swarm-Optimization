# Particle Swarm Optimization

A Java implementation of Vanilla Particle Swarm Optimization (PSO) with convergence visualization.

[![CI](https://github.com/GrahlmanMatthew/Particle-Swarm-Optimization/actions/workflows/ci.yml/badge.svg)](https://github.com/GrahlmanMatthew/Particle-Swarm-Optimization/actions/workflows/ci.yml)
![GitHub release](https://img.shields.io/github/v/release/GrahlmanMatthew/Particle-Swarm-Optimization)

## How it works

Particle Swarm Optimization is a population-based stochastic search algorithm inspired by the flocking behaviour of birds. A swarm of **N** particles moves through a **D**-dimensional search space, each holding a position and a velocity. At every iteration, each particle evaluates the benchmark function at its current position and updates its velocity using three forces:

- **Inertia (`w`)** — the particle keeps moving in its current direction. A higher `w` encourages exploration; a lower `w` encourages exploitation of known good regions.
- **Cognitive term (`c1`)** — attraction toward the particle's own personal best position ever found, scaled by a random factor `r1 ∈ [0, 1]`.
- **Social term (`c2`)** — attraction toward the swarm's global best position ever found, scaled by a random factor `r2 ∈ [0, 1]`.

The velocity update at each iteration is:

```
v(t+1) = w·v(t) + c1·r1·(personalBest − x) + c2·r2·(globalBest − x)
x(t+1) = x(t) + v(t+1)
```

Positions are clamped to the function's bounds after each update. The algorithm runs for a fixed number of iterations and records the global best fitness (the lowest function value any particle has ever found) at each step, producing the convergence curve shown in the charts below.

This implementation runs against two classic benchmark functions, both with a global minimum of **0** at the origin:

- **Rastrigin** — a grid of local optima over `[−5.12, 5.12]^D`. Highly multimodal; the swarm often gets trapped in a local minimum and stagnates.
- **Ackley** — a nearly flat outer plate with a steep central well over `[−32.768, 32.768]^D`. PSO navigates it well because the landscape has a clear gradient toward the global minimum.

A **random search** baseline runs in parallel: each iteration it samples N fresh random positions and records the best fitness ever found. This is drawn as a dashed reference line — the gap between it and the PSO curve shows how much the swarm's collective memory helps.

## Output

### Rastrigin (D=30, N=30, 1000 iterations, 5 runs)

![Rastrigin convergence chart](output/rastrigin_convergence.png)

PSO (blue runs, lilac average) converges rapidly in the first ~200 iterations before stagnating around 73–106 — well above the global minimum of 0, illustrating premature convergence on a highly multimodal landscape. Random search best (dashed coral) sits at ~315, showing the swarm's collective memory provides a large advantage even when it stagnates.

### Ackley (D=30, N=30, 1000 iterations, 5 runs)

![Ackley convergence chart](output/ackley_convergence.png)

PSO converges to ~0.93–3.0, very close to the global minimum of 0. The smooth landscape allows the swarm to follow the gradient toward the centre. Random search best sits at ~19.8 — PSO is roughly 10× better.

## Prerequisites

- Java 21
- Maven (or use the included `./mvnw` wrapper — no separate Maven required)

## Installation and setup

```bash
git clone https://github.com/GrahlmanMatthew/Particle-Swarm-Optimization.git
cd Particle-Swarm-Optimization
pre-commit install
pre-commit install --hook-type commit-msg
```

## Usage

Run with defaults (D=30, 30 particles, 1000 iterations, 5 runs):

```bash
./mvnw -q exec:java
```

Override any parameter via CLI flags:

```bash
./mvnw -q exec:java -Dexec.args="--dimensions 30 --particles 30 --iterations 1000 --runs 5 --w 0.729 --c1 1.496 --c2 1.496"
```

Output PNGs are written to `output/`:
- `output/rastrigin_convergence.png`
- `output/ackley_convergence.png`

### Running the executable JAR

Build the JAR first (bundles all dependencies into a single file):

```bash
./mvnw package -q
```

Then run it directly — no Maven required:

```bash
java -jar target/pso-0.1.0-jar-with-dependencies.jar --dimensions 30
```

Pre-built JARs are attached to each [GitHub release](https://github.com/GrahlmanMatthew/Particle-Swarm-Optimization/releases).

## Configuration

| Flag | Default | Description |
|---|---|---|
| `--dimensions` | 30 | Search space dimensions D (20–40) |
| `--particles` | 30 | Number of particles N in the swarm |
| `--iterations` | 1000 | Iterations per run |
| `--runs` | 5 | Independent runs per benchmark |
| `--w` | 0.729 | Inertia weight — controls how much of the previous velocity is carried forward |
| `--c1` | 1.496 | Cognitive acceleration — how strongly each particle is pulled toward its personal best |
| `--c2` | 1.496 | Social acceleration — how strongly each particle is pulled toward the swarm's global best |

## Running the tests

```bash
./mvnw verify
```

Runs unit tests, Spotless formatting check, and Checkstyle in one command.
