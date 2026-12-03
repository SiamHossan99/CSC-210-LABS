import java.io.*;
import java.util.ArrayList;

public class ProcessCreatureFile {

    private ArrayList<Creature> creatures = new ArrayList<>();

    public void load(String filename) throws IOException {
        ArrayList<Creature> loaded = new ArrayList<>();

        try (BufferedReader reader =
                new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    loaded.add(Creature.fromCSV(line));
                }
            }
        }

        creatures = loaded;
    }

    public ArrayList<Creature> getCreatures() {
        return creatures;
    }

    public void addCreature(Creature c) {
        creatures.add(c);
    }

    public void updateCreature(int index, Creature c) {
        creatures.set(index, c);
    }

    public void removeCreature(int index) {
        creatures.remove(index);
    }

    public void save(String filename) throws IOException {
        try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(filename))) {

            for (Creature c : creatures) {
                writer.write(c.toCSV());
                writer.newLine();
            }
        }
    }

    public static void main(String[] args) {
        ProcessCreatureFile file = new ProcessCreatureFile();

        try {
            file.load("creature-data.csv");

            for (Creature c : file.getCreatures()) {
                System.out.println(c);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
