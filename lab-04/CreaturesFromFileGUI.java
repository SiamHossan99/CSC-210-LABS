import javax.swing.*;
import java.awt.*;

public class CreaturesFromFileGUI extends JFrame {

    ProcessCreatureFile file = new ProcessCreatureFile();

    DefaultListModel<String> model = new DefaultListModel<>();
    JList<String> list = new JList<>(model);

    JTextField name = new JTextField();
    JTextField weight = new JTextField();
    JTextField color = new JTextField();

    JTextArea area = new JTextArea();

    String filename = "creature-data.csv";

    public CreaturesFromFileGUI() {

        setTitle("Creatures From File GUI");
        setSize(900, 350);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        list.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        JPanel fields = new JPanel(new GridLayout(3, 2));

        fields.add(new JLabel("Name:"));
        fields.add(name);
        fields.add(new JLabel("Weight:"));
        fields.add(weight);
        fields.add(new JLabel("Color:"));
        fields.add(color);

        JPanel panel = new JPanel(new GridLayout(1, 3));

        panel.add(new JScrollPane(list));
        panel.add(fields);
        panel.add(new JScrollPane(area));

        JButton open = new JButton("Open File");
        JButton save = new JButton("Save");
        JButton add = new JButton("Add");
        JButton remove = new JButton("Remove");
        JButton growl = new JButton("Growl");
        JButton saveFile = new JButton("Save to File");

        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showCreature();
            }
        });

        save.addActionListener(e -> {
            int index = list.getSelectedIndex();

            if (index >= 0) {
                try {
                    file.updateCreature(index, readFields());
                    refreshList(index);
                } catch (Exception ex) {
                    showError(ex);
                }
            }
        });

        add.addActionListener(e -> {
            try {
                file.addCreature(readFields());
                refreshList(file.getCreatures().size() - 1);
            } catch (Exception ex) {
                showError(ex);
            }
        });

        remove.addActionListener(e -> {
            int index = list.getSelectedIndex();

            if (index >= 0) {
                file.removeCreature(index);
                refreshList(Math.min(index,
                        file.getCreatures().size() - 1));
            }
        });

        growl.addActionListener(e -> {
            int index = list.getSelectedIndex();

            if (index >= 0) {
                file.getCreatures().get(index).growl();
            }
        });

        open.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();

            if (chooser.showOpenDialog(this)
                    == JFileChooser.APPROVE_OPTION) {
                loadFile(chooser.getSelectedFile()
                        .getAbsolutePath());
            }
        });

        saveFile.addActionListener(e -> {
            try {
                file.save(filename);
                JOptionPane.showMessageDialog(this,
                        "File saved successfully!");
            } catch (Exception ex) {
                showError(ex);
            }
        });

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT));

        buttons.add(open);
        buttons.add(growl);
        buttons.add(add);
        buttons.add(remove);
        buttons.add(saveFile);
        buttons.add(save);

        add(panel, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        loadFile(filename);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private Creature readFields() {
        return new Creature(
                name.getText(),
                Double.parseDouble(weight.getText()),
                color.getText());
    }

    private void loadFile(String path) {
        try {
            file.load(path);
            filename = path;
            refreshList(0);
        } catch (Exception ex) {
            showError(ex);
        }
    }

    private void refreshList(int index) {
        model.clear();

        for (Creature c : file.getCreatures()) {
            model.addElement(c.getName());
        }

        if (index >= 0 && index < model.size()) {
            list.setSelectedIndex(index);
            showCreature();
        } else {
            name.setText("");
            weight.setText("");
            color.setText("");
            area.setText("");
        }
    }

    private void showCreature() {
        int index = list.getSelectedIndex();

        if (index >= 0) {
            Creature c = file.getCreatures().get(index);

            name.setText(c.getName());
            weight.setText(String.valueOf(c.getWeight()));
            color.setText(c.getColor());

            area.setText(c.toString());
        }
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this,
                ex.getMessage(), "Error",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        new CreaturesFromFileGUI();
    }
}
