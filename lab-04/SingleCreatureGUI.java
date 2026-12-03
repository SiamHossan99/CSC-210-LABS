
import javax.swing.*;
import java.awt.*;

public class SingleCreatureGUI {

    public static void main(String[] args) {

        Creature creature = new Creature("dragon", 500, "green");

        JFrame frame = new JFrame("Single Creature GUI");
        frame.setSize(600, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField name = new JTextField(creature.getName());
        JTextField weight = new JTextField(
                String.valueOf(creature.getWeight()));
        JTextField color = new JTextField(creature.getColor());

        JTextArea area = new JTextArea(creature.toString());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JPanel panel = new JPanel(new GridLayout(3, 2));

        panel.add(new JLabel("Name:"));
        panel.add(name);
        panel.add(new JLabel("Weight:"));
        panel.add(weight);
        panel.add(new JLabel("Color:"));
        panel.add(color);

        JButton save = new JButton("Save");
        JButton growl = new JButton("Growl");

        save.addActionListener(e -> {
            try {
                Creature updated = new Creature(
                    name.getText(),
                    Double.parseDouble(weight.getText()),
                    color.getText());

                creature.setName(updated.getName());
                creature.setWeight(updated.getWeight());
                creature.setColor(updated.getColor());

                area.setText(creature.toString());

            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Invalid input");
            }
        });

        growl.addActionListener(e -> {
            creature.growl();
        });

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        buttons.add(growl);
        buttons.add(save);

        frame.add(panel, BorderLayout.WEST);
        frame.add(new JScrollPane(area), BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}

