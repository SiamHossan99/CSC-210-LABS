package gui;

import ecosystem.*;
import javax.swing.*;
import java.awt.*;

public class EcosystemGUI extends JFrame {

    private World world;
    private JButton[][] cells;
    private JLabel status;
    private JTextArea log = new JTextArea(5, 40);
    private javax.swing.Timer timer;
    private int selectedX = -1;
    private int selectedY = -1;
    private JTextArea details = new JTextArea(15, 22);

    public EcosystemGUI() {

        world = new World(10, 20);

        try {
            world = loadWorld(new java.io.File("world.config"));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

        setTitle("Ecosystem GUI");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel grid = new JPanel(
            new GridLayout(world.getRows(), world.getCols())
        );

        cells = new JButton[world.getRows()][world.getCols()];

        for (int y = 0; y < world.getRows(); y++) {
            for (int x = 0; x < world.getCols(); x++) {

                cells[y][x] = new JButton(".");
                cells[y][x].setBackground(Color.LIGHT_GRAY);
                final int cx = x;
                final int cy = y;

                cells[y][x].setMargin(new Insets(0,0,0,0));
                cells[y][x].setFont(new Font("Arial", Font.BOLD, 12));
                cells[y][x].setUI(
                    new javax.swing.plaf.basic.BasicButtonUI()
                );
                cells[y][x].setOpaque(true);
                cells[y][x].setForeground(Color.BLACK);
                cells[y][x].setBorderPainted(false);

                cells[y][x].addActionListener(
                    e -> showCell(cx, cy)
                );

                cells[y][x].setUI(
                    new javax.swing.plaf.basic.BasicButtonUI()
                );
                cells[y][x].setBorder(
                    BorderFactory.createLineBorder(Color.GRAY)
                );
                cells[y][x].setBorderPainted(true);
                cells[y][x].setMargin(new Insets(0,0,0,0));
                grid.add(cells[y][x]);
            }
        }

        status = new JLabel("Turn: 0");

        JButton step = new JButton("Step");

        step.addActionListener(e -> {
            advanceTurn();
        });

        JPanel controls = new JPanel();
        JButton play = new JButton("Play");
        JButton pause = new JButton("Pause");

        timer = new javax.swing.Timer(
            500, e -> advanceTurn()
        );

        play.addActionListener(e -> timer.start());
        pause.addActionListener(e -> timer.stop());

        JSlider speed = new JSlider(100, 1500, 500);
        speed.addChangeListener(e ->
            timer.setDelay(speed.getValue())
        );

        JButton reset = new JButton("Reset");
        JButton load = new JButton("Load");

        reset.addActionListener(e ->
            reloadWorld(currentFile)
        );

        load.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser(".");
            if (chooser.showOpenDialog(this)
                    == JFileChooser.APPROVE_OPTION) {
                reloadWorld(chooser.getSelectedFile());
            }
        });

        controls.add(reset);
        controls.add(load);
        controls.add(step);
        controls.add(play);
        controls.add(pause);
        controls.add(new JLabel("Delay (ms):"));
        controls.add(speed);
        controls.add(status);

        details.setEditable(false);
        details.setLineWrap(true);
        details.setWrapStyleWord(true);
        details.setText("Select a cell to view information.");

        add(new JScrollPane(details), BorderLayout.EAST);
        add(grid, BorderLayout.CENTER);
        log.setEditable(false);
        log.setText("Simulation initialized.\\n");

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.add(controls, BorderLayout.NORTH);
        bottom.add(new JScrollPane(log), BorderLayout.CENTER);

        add(bottom, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        refreshGrid();
        setVisible(true);
    }

    private void advanceTurn() {
        world.takeTurn();
        refreshGrid();

        log.append("Turn " + world.getTurn()
            + " | Creatures: "
            + world.countCreatures() + "\n");

        log.setCaretPosition(log.getDocument().getLength());

        if (selectedX >= 0 && selectedY >= 0) {
            showCell(selectedX, selectedY);
        }
    }

    private void showCell(int x, int y) {
        selectedX = x;
        selectedY = y;
        Tile tile = world.getTile(x, y);

        String info = "Position: " + x + ", " + y;
        info += "\nWater: " + tile.getWater();
        info += "\nTemperature: " + tile.getTemperature();
        info += "\nNutrient: " + tile.getNutrient();

        for (Creature c : tile.getCreatures()) {
            info += "\n" + c.toString();
        }

        details.setText(info);
    }

    private java.io.File currentFile =
        new java.io.File("world.config");

    private World loadWorld(java.io.File file)
            throws Exception {

        World w = new World(10, 20);

        for (String line : java.nio.file.Files.readAllLines(
                file.toPath())) {

            line = line.trim();

            if (!line.startsWith("species="))
                continue;

            java.util.Map<String, String> data =
                new java.util.HashMap<>();

            for (String part : line.split("\\s+")) {
                String[] pair = part.split("=", 2);
                if (pair.length == 2)
                    data.put(pair[0], pair[1]);
            }

            String name = data.get("name");
            Creature c;

            switch (data.get("species")) {
                case "Bird": c = new Bird(name); break;
                case "Fish": c = new Fish(name); break;
                case "Mammal": c = new Mammal(name); break;
                case "Tree": c = new Tree(name); break;
                case "Flower": c = new Flower(name); break;
                case "Moss": c = new Moss(name); break;
                default: continue;
            }

            w.addCreature(c,
                Integer.parseInt(data.get("x")),
                Integer.parseInt(data.get("y")));
        }

        return w;
    }

    private void reloadWorld(java.io.File file) {
        try {
            World next = loadWorld(file);
            timer.stop();
            world = next;
            currentFile = file;

            selectedX = -1;
            selectedY = -1;

            details.setText("Select a cell.");
            log.setText("World loaded.\n");
            refreshGrid();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                e.getMessage());
        }
    }

    private void refreshGrid() {

        for (int y = 0; y < world.getRows(); y++) {
            for (int x = 0; x < world.getCols(); x++) {

                char symbol = world.getTile(x, y).getSymbol();
                cells[y][x].setText(String.valueOf(symbol));

                Color color = Color.LIGHT_GRAY;

                switch (symbol) {
                    case 'B': color = Color.YELLOW; break;
                    case 'F': color = Color.CYAN; break;
                    case 'M': color = Color.ORANGE; break;
                    case 'T': color = Color.GREEN; break;
                    case 'P': color = Color.PINK; break;
                    case 'S': color = new Color(80,180,90); break;
                }

                cells[y][x].setBackground(color);
            }
        }

        status.setText("Turn: " + world.getTurn());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(EcosystemGUI::new);
    }
}
