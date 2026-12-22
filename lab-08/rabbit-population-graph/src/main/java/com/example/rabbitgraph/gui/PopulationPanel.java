package com.example.rabbitgraph.gui;

import javax.swing.*;
import java.awt.*;

import com.example.rabbitgraph.model.LogisticMap;

/**
 * The line plot of a logistic-map orbit: generation along the x-axis,
 * population {@code x} in [0,1] up the y-axis, with light grid lines, tick
 * labels on both axes and a title.
 *
 * <p>The panel keeps the current orbit in an array.  {@link #updateSimulation}
 * recomputes that array from the model and calls {@code repaint()};
 * {@link #paintComponent} only draws what is in the array.  This is the
 * model/paint split: computing happens once per change, drawing happens
 * whenever Swing asks.
 */
public class PopulationPanel extends JPanel {
    /** The orbit being drawn: {@code population[i]} is generation {@code i}; null until the first update. */
    private double[] population;

    /** Creates an empty panel; nothing is drawn until {@link #updateSimulation} is called. */
    public PopulationPanel() {
    }

    /**
     * Recomputes the orbit for the given parameters and schedules a repaint.
     *
     * @param r          the growth rate in [0,4]
     * @param x0         the initial population in [0,1]
     * @param iterations how many generations to compute and plot
     */
    public void updateSimulation(double r, double x0, int iterations) {
        population = LogisticMap.orbit(r, x0, iterations);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (population == null) return;
        drawGraph((Graphics2D) g);
    }

    private void drawGraph(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int left = 65, right = 20, top = 30, bottom = 50;
        int plotW = width - left - right;
        int plotH = height - top - bottom;

        // Background
        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, width, height);

        // Title
        g2.setColor(Color.BLACK);
        g2.drawString("Rabbit Population (x) over Iterations", left, top - 10);

        // Horizontal grid lines and y-axis tick marks
        g2.setFont(g2.getFont().deriveFont(11f));
        double[] yTicks = {0.0, 0.25, 0.5, 0.75, 1.0};
        for (double tick : yTicks) {
            int ty = mapToScreen(tick, 0, 1, top + plotH, top);
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(left, ty, left + plotW, ty);
            g2.setColor(Color.BLACK);
            g2.drawLine(left - 4, ty, left, ty);
            g2.drawString(String.format("%.2f", tick), left - 38, ty + 4);
        }

        // X-axis tick marks
        int tickStep = Math.max(1, (population.length - 1) / 10);
        for (int i = 0; i <= population.length - 1; i += tickStep) {
            int tx = mapToScreen(i, 0, population.length - 1, left, left + plotW);
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(tx, top, tx, top + plotH);
            g2.setColor(Color.BLACK);
            g2.drawLine(tx, top + plotH, tx, top + plotH + 4);
            g2.drawString(String.valueOf(i), tx - 8, top + plotH + 18);
        }

        // Axes (drawn on top of grid)
        g2.setColor(Color.BLACK);
        g2.drawLine(left, top + plotH, left + plotW, top + plotH); // x-axis
        g2.drawLine(left, top, left, top + plotH);                  // y-axis

        // Axis labels
        g2.drawString("Iterations", left + plotW / 2 - 25, height - 8);

        Graphics2D g2r = (Graphics2D) g2.create();
        g2r.rotate(-Math.PI / 2, 14, top + plotH / 2);
        g2r.drawString("Population (x)", 14 - 42, top + plotH / 2 + 4);
        g2r.dispose();

        // Plot
        g2.setColor(Color.RED);
        g2.setStroke(new BasicStroke(1.5f));
        for (int i = 1; i < population.length; i++) {
            int x1 = mapToScreen(i - 1, 0, population.length - 1, left, left + plotW);
            int y1 = mapToScreen(population[i - 1], 0, 1, top + plotH, top);
            int x2 = mapToScreen(i, 0, population.length - 1, left, left + plotW);
            int y2 = mapToScreen(population[i], 0, 1, top + plotH, top);
            g2.drawLine(x1, y1, x2, y2);
        }
    }

    // Maps a value from one range to a screen coordinate.
    private int mapToScreen(double value, double srcMin, double srcMax, int dstMin, int dstMax) {
        return (int) (dstMin + (value - srcMin) * (dstMax - dstMin) / (srcMax - srcMin));
    }
}
