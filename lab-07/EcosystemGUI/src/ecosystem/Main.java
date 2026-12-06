package ecosystem;

import java.io.*;
import java.util.HashMap;

public class Main {

    public static HashMap<String, String> parseLine(String line) {

        HashMap<String, String> values = new HashMap<>();

        String[] parts = line.split(" ");

        for (String part : parts) {
            String[] pair = part.split("=", 2);

            if (pair.length == 2) {
                values.put(pair[0], pair[1]);
            }
        }

        return values;
    }

    public static Creature createCreature(String species, String name) {

        switch (species) {

            case "Bird":
                return new Bird(name);

            case "Mammal":
                return new Mammal(name);

            case "Fish":
                return new Fish(name);

            case "Tree":
                return new Tree(name);

            case "Flower":
                return new Flower(name);

            case "Moss":
                return new Moss(name);

            default:
                throw new IllegalArgumentException(
                        "Unknown species: " + species);
        }
    }

    public static void main(String[] args) {

        World world = null;

        String filename = "world.config";

        if (args.length > 0) {
            filename = args[0];
        }

        try (BufferedReader reader =
                new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                HashMap<String, String> values = parseLine(line);

                if (world == null) {

                    int rows = Integer.parseInt(values.get("rows"));
                    int cols = Integer.parseInt(values.get("cols"));

                    world = new World(rows, cols);

                } else {

                    String species = values.get("species");
                    String name = values.get("name");

                    int x = Integer.parseInt(values.get("x"));
                    int y = Integer.parseInt(values.get("y"));

                    Creature creature = createCreature(species, name);

                    world.addCreature(creature, x, y);
                }
            }

            if (world == null) {
                System.out.println("World configuration is empty.");
                return;
            }

            System.out.println("Loaded " +
                    world.countCreatures() + " creatures.");

            for (int i = 0; i < 100; i++) {

                world.takeTurn();
                world.printWorld();

                for (int y = 0; y < world.getRows(); y++) {
                    for (int x = 0; x < world.getCols(); x++) {
                        for (Creature c : world.getTile(x, y).getCreatures()) {
                            System.out.println(c);
                        }
                    }
                }

                System.out.println();
            }

            System.out.println("Simulation completed.");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
