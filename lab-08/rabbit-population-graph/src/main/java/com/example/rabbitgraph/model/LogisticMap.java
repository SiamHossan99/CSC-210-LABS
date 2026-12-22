package com.example.rabbitgraph.model;

/**
 * The logistic map {@code x(n+1) = r * x(n) * (1 - x(n))}: a normalised
 * rabbit population {@code x} in [0,1] (a fraction of the carrying capacity)
 * and a growth rate {@code r} in [0,4].
 *
 * <p>For {@code r < 1} the population dies out; for {@code 1 < r < 3} it
 * settles on the fixed point {@code 1 - 1/r}; just past 3 it oscillates
 * between two values, then four, eight, ...; beyond about 3.57 it is chaotic
 * and two starting values a billionth apart drift completely apart within a
 * few dozen generations.  The {@code gui} package plots the orbit this class
 * computes.
 */
public final class LogisticMap {

    private LogisticMap() {
        // static helpers only
    }

    /**
     * Applies the map once.
     *
     * @param r the growth rate
     * @param x this generation's population, normally in [0,1]
     * @return next generation's population, {@code r * x * (1 - x)}
     */
    public static double next(double r, double x) {
        return r * x * (1 - x);
    }

    /**
     * Iterates the map from {@code x0} and returns every generation in order,
     * {@code x0} first, so that {@code orbit[i]} is generation {@code i}.
     *
     * @param r          the growth rate
     * @param x0         the initial population (generation 0)
     * @param iterations how many generations to return, at least 1
     * @return an array of length {@code iterations} holding generations
     *         {@code 0 .. iterations-1}
     */
    public static double[] orbit(double r, double x0, int iterations) {
        double[] population = new double[iterations];
        population[0] = x0;
        for (int i = 1; i < iterations; i++) {
            population[i] = next(r, population[i - 1]);
        }
        return population;
    }
}
