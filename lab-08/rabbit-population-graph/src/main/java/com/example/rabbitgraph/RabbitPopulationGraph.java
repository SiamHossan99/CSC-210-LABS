package com.example.rabbitgraph;

import javax.swing.*;
import java.awt.*;

import com.example.rabbitgraph.gui.PopulationPanel;

/**
 * Rabbit Population Graph: a line plot of the logistic map
 * {@code x(n+1) = r * x(n) * (1 - x(n))} with interactive controls.
 *
 * <p>Type a growth rate {@code r} in [0,4] and an initial population
 * {@code x0} in [0,1], press Draw, and the panel below recomputes the orbit
 * and repaints it.  The slider changes how many generations are plotted
 * (50 to 1000) and redraws as soon as it is released.  Watch the curve go
 * extinct for small {@code r}, settle on one value, start to oscillate, and
 * finally turn chaotic as {@code r} approaches 4.
 *
 * <p>This class is the window and its input validation; the plot is
 * {@link PopulationPanel} in the {@code gui} package and the iteration is
 * {@link com.example.rabbitgraph.model.LogisticMap} in {@code model}.  Build,
 * run and test with Maven — see the README's "Build and run" and "Project
 * layout".
 */
public class RabbitPopulationGraph extends JFrame {
    /** Growth rate currently plotted; replaced only when Draw accepts a valid value. */
    private double r = 3.5;
    /** Initial population currently plotted. */
    private double x0 = 0.5;
    /** Number of generations plotted; follows the slider. */
    private int iterations = 200;

    /** Text field the user types {@code r} into. */
    private JTextField rField;
    /** Text field the user types {@code x0} into. */
    private JTextField x0Field;
    /** The plot in the centre of the window. */
    private PopulationPanel graphPanel;

    /**
     * Builds the window: the input row along the top and the plot in the
     * centre, already drawn for the default {@code r = 3.5}, {@code x0 = 0.5}
     * and 200 iterations.
     */
    public RabbitPopulationGraph() {
        setTitle("Rabbit Population - Logistic Map");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new FlowLayout());

        inputPanel.add(new JLabel("Growth Rate r ∈ [0,4]:"));
        rField = new JTextField(String.valueOf(r), 5);
        inputPanel.add(rField);

        inputPanel.add(new JLabel("Initial Population x₀ ∈ [0,1]:"));
        x0Field = new JTextField(String.valueOf(x0), 5);
        inputPanel.add(x0Field);

        JButton drawButton = new JButton("Draw");
        drawButton.addActionListener(e -> applyParameters());
        inputPanel.add(drawButton);

        inputPanel.add(new JLabel("Iterations:"));
        JSlider iterationSlider = new JSlider(JSlider.HORIZONTAL, 50, 1000, iterations);
        iterationSlider.setMajorTickSpacing(150);
        iterationSlider.setMinorTickSpacing(50);
        iterationSlider.setPaintTicks(true);
        iterationSlider.setPaintLabels(true);
        iterationSlider.addChangeListener(e -> {
            if (!iterationSlider.getValueIsAdjusting()) {
                iterations = iterationSlider.getValue();
                graphPanel.updateSimulation(r, x0, iterations);
            }
        });
        inputPanel.add(iterationSlider);

        add(inputPanel, BorderLayout.NORTH);

        graphPanel = new PopulationPanel();
        graphPanel.updateSimulation(r, x0, iterations);
        add(graphPanel, BorderLayout.CENTER);
    }

    /**
     * Reads {@code r} and {@code x0} from the text fields, rejects anything
     * that is not a number in range with a dialog, and otherwise redraws.
     */
    private void applyParameters() {
        double newR, newX0;
        try {
            newR = Double.parseDouble(rField.getText());
            newX0 = Double.parseDouble(x0Field.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
            return;
        }
        if (newR < 0 || newR > 4) {
            JOptionPane.showMessageDialog(this, "r must be between 0 and 4.");
            return;
        }
        if (newX0 < 0 || newX0 > 1) {
            JOptionPane.showMessageDialog(this, "x₀ must be between 0 and 1.");
            return;
        }
        r = newR;
        x0 = newX0;
        graphPanel.updateSimulation(r, x0, iterations);
    }

    /**
     * Application entry point: opens the window on the Swing event dispatch
     * thread.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new RabbitPopulationGraph().setVisible(true));
    }
}
