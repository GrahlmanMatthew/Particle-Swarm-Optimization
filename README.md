# Particle Swarm Optimization

A Java implementation of Vanilla Particle Swarm Optimization (PSO) with convergence visualization.

[![CI](https://github.com/GrahlmanMatthew/Particle-Swarm-Optimization/actions/workflows/ci.yml/badge.svg)](https://github.com/GrahlmanMatthew/Particle-Swarm-Optimization/actions/workflows/ci.yml)
![GitHub release](https://img.shields.io/github/v/release/GrahlmanMatthew/Particle-Swarm-Optimization)

<!-- Demo GIF goes here — record with output/rastrigin_convergence.png and output/ackley_convergence.png visible -->

## How it works

Particle Swarm Optimization is a population-based stochastic search algorithm inspired by the flocking behaviour of birds. A swarm of particles moves through a high-dimensional search space, with each particle's velocity influenced by three forces: its own momentum (inertia), attraction to its personal best position (cognitive term), and attraction to the swarm's global best position (social term).

This implementation runs against two classic benchmark functions:

- **Rastrigin** — a grid of local optima over `[−5.12, 5.12]^D`. Tests escape from local traps.
- **Ackley** — a nearly flat plate with a steep central well over `[−32.768, 32.768]^D`. Tests resistance to stagnation.

Each run produces a convergence chart showing global best fitness per iteration for all PSO runs, their average, and the random search baseline.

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

Or run the fat JAR directly:

```bash
java -jar target/pso-0.1.0-jar-with-dependencies.jar --dimensions 30
```

## Configuration

| Flag | Default | Description |
|---|---|---|
| `--dimensions` | 30 | Search space dimensions (20–40) |
| `--particles` | 30 | Number of particles in the swarm |
| `--iterations` | 1000 | Iterations per run |
| `--runs` | 5 | Independent runs per benchmark |
| `--w` | 0.729 | Inertia weight |
| `--c1` | 1.496 | Cognitive acceleration coefficient |
| `--c2` | 1.496 | Social acceleration coefficient |

## Running the tests

```bash
./mvnw verify
```

Runs unit tests, Spotless formatting check, and Checkstyle in one command.
