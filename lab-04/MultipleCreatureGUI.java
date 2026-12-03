
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class MultipleCreatureGUI {

    public static void main(String[] args) {

        ArrayList<Creature> creatures = new ArrayList<>();

        creatures.add(new Creature("dragon", 500, "green"));
        creatures.add(new Creature("tiger", 250, "orange"));
        creatures.add(new Creature("wolf", 80, "gray"));

        JFrame frame = new JFrame("Multiple Creature GUI");
        frame.setSize(800, 350);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        DefaultListModel<String> model = new DefaultListModel<>();

        for (Creature c : creatures) {
            model.addElement(c.getName());
        }

        JList<String> list = new JList<>(model);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JTextField name = new JTextField();
        JTextField weight = new JTextField();
        JTextField color = new JTextField();

        JTextArea area = new JTextArea();
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        JPanel fields = new JPanel(new GridLayout(3, 2));

        fields.add(new JLabel("Name:"));
        fields.add(name);
        fields.add(new JLabel("Weight:"));
        fields.add(weight);
        fields.add(new JLabel("Color:"));
        fields.add(color);

        list.addListSelectionListener(e -> {

            int index = list.getSelectedIndex();

            if (index >= 0) {
                Creature c = creatures.get(index);

                name.setText(c.getName());
                weight.setText(String.valueOf(c.getWeight()));
                color.setText(c.getColor());

                area.setText(c.toString());
            }
        });

        JButton save = new JButton("Save");
        JButton growl = new JButton("Growl");

        save.addActionListener(e -> {

            int index = list.getSelectedIndex();

            if (index >= 0) {
                try {
                    Creature c = creatures.get(index);

                    Creature updated = new Creature(
                        name.getText(),
                        Double.parseDouble(weight.getText()),
                        color.getText());

                    c.setName(updated.getName());
                    c.setWeight(updated.getWeight());
                    c.setColor(updated.getColor());

                    model.set(index, c.getName());
                    area.setText(c.toString());

                } catch (IllegalArgumentException ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid input");
                }
            }
        });

        growl.addActionListener(e -> {

            int index = list.getSelectedIndex();

            if (index >= 0) {
                creatures.get(index).growl();
            }
        });

        JPanel mainPanel = new JPanel(new GridLayout(1, 3));

        mainPanel.add(new JScrollPane(list));
        mainPanel.add(fields);
        mainPanel.add(new JScrollPane(area));

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        buttons.add(growl);
        buttons.add(save);

        frame.add(mainPanel, BorderLayout.CENTER);
        frame.add(buttons, BorderLayout.SOUTH);

        list.setSelectedIndex(0);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

