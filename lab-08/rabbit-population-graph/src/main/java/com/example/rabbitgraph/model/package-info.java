/**
 * The logistic map, with no Swing in it.
 *
 * <p>{@link com.example.rabbitgraph.model.LogisticMap} computes one generation
 * and whole orbits of {@code x(n+1) = r * x(n) * (1 - x(n))}.  The
 * {@code gui} package turns the resulting array into a line plot; because
 * nothing here needs a display, the JUnit tests in {@code src/test/java}
 * check the numbers headless.
 */
package com.example.rabbitgraph.model;
