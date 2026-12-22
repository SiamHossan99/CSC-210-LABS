package com.example.rabbitgraph.model;

import org.junit.jupiter.api.Test;

import static com.example.rabbitgraph.model.LogisticMap.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * The logistic map's four regimes, checked on the numbers the lab asks
 * students to discover: extinction below r = 1, the fixed point 1 - 1/r for
 * 1 &lt; r &lt; 3, the 2-cycle at r = 3.2, and chaos at r = 3.9.
 */
class LogisticMapTest {

    private static final double EPS = 1e-9;

    @Test void nextAppliesTheFormulaOnce() {
        assertEquals(3.5 * 0.5 * 0.5, next(3.5, 0.5), EPS);
        assertEquals(0.0, next(2.0, 0.0), EPS, "x = 0 stays at 0");
        assertEquals(0.0, next(2.0, 1.0), EPS, "x = 1 collapses to 0");
    }

    @Test void orbitHasRequestedLengthAndStartsAtX0() {
        double[] orbit = orbit(3.5, 0.5, 200);
        assertEquals(200, orbit.length);
        assertEquals(0.5, orbit[0], EPS);
        assertEquals(next(3.5, 0.5), orbit[1], EPS, "x1 = r * x0 * (1 - x0)");
        assertEquals(next(3.5, orbit[198]), orbit[199], EPS, "each entry is next() of the one before");
    }

    @Test void orbitOfLengthOneIsJustX0() {
        assertArrayEquals(new double[]{0.3}, orbit(2.0, 0.3, 1), EPS);
    }

    @Test void populationStaysInUnitIntervalForRUpToFour() {
        for (double r : new double[]{0.5, 1.0, 2.5, 3.2, 3.9, 4.0}) {
            for (double x : orbit(r, 0.5, 1000)) {
                assertTrue(x >= 0.0 && x <= 1.0, "r=" + r + " produced x=" + x);
            }
        }
    }

    @Test void rBelowOneGoesExtinct() {
        double[] orbit = orbit(0.8, 0.5, 200);
        assertEquals(0.0, orbit[199], 1e-12, "population dies out when r < 1");
    }

    @Test void rBetweenOneAndThreeSettlesOnFixedPoint() {
        for (double r : new double[]{1.5, 2.0, 2.5, 2.9}) {
            double[] orbit = orbit(r, 0.5, 500);
            assertEquals(1 - 1 / r, orbit[499], 1e-6, "fixed point 1 - 1/r at r=" + r);
        }
        // r = 2.5 reaches 0.6 exactly in double arithmetic within 200 steps
        assertEquals(0.6, orbit(2.5, 0.5, 200)[199], EPS);
    }

    @Test void rThreePointTwoOscillatesBetweenTwoValues() {
        double[] orbit = orbit(3.2, 0.5, 300);
        double a = orbit[298], b = orbit[299];
        assertEquals(0.5130445095, Math.min(a, b), 1e-9);
        assertEquals(0.7994554905, Math.max(a, b), 1e-9);
        assertEquals(a, next(3.2, b), 1e-9, "period 2: f(f(a)) == a");
        assertEquals(orbit[296], orbit[298], 1e-9);
    }

    @Test void rThreePointNineIsSensitiveToTheGrowthRate() {
        double[] p = orbit(3.9, 0.5, 60);
        double[] q = orbit(3.9 + 1e-9, 0.5, 60);
        assertTrue(Math.abs(p[10] - q[10]) < 1e-6, "still indistinguishable after 10 steps");
        assertTrue(Math.abs(p[50] - q[50]) > 0.01, "completely different after ~50 steps");
    }

    @Test void rThreePointNineIsSensitiveToTheStartingPopulation() {
        double[] p = orbit(3.9, 0.2, 60);
        double[] q = orbit(3.9, 0.2 + 1e-9, 60);
        assertTrue(Math.abs(p[50] - q[50]) > 0.01);
    }
}
