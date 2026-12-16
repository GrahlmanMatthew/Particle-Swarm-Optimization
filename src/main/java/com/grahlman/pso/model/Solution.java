package com.grahlman.pso.model;

import java.util.List;

/**
 * Immutable snapshot of a position and its fitness value (preserved from original assignment).
 *
 * <p>Used to track personal best and global best without carrying a velocity.
 */
public record Solution(List<Double> position, double fitness) {}
