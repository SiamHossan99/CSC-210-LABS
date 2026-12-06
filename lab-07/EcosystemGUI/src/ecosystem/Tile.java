package ecosystem;

import java.util.ArrayList;

public class Tile implements TurnTaker {

    private ArrayList<Creature> creatures = new ArrayList<>();

    private int water;
    private int temperature;
    private int nutrient;

    public Tile() {
        this(50, 25, 50);
    }

    public Tile(int water, int temperature, int nutrient) {
        this.water = water;
        this.temperature = temperature;
        this.nutrient = nutrient;
    }

    public int getWater() {
        return water;
    }

    public int getTemperature() {
        return temperature;
    }

    public int getNutrient() {
        return nutrient;
    }

    public void setWater(int water) {
        this.water = water;
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
    }

    public void setNutrient(int nutrient) {
        this.nutrient = nutrient;
    }

    public ArrayList<Creature> getCreatures() {
        return creatures;
    }

    public void addCreature(Creature creature) {
        creatures.add(creature);
    }

    public void removeCreature(Creature creature) {
        creatures.remove(creature);
    }

    @Override
    public void takeTurn(World world) {
        for (Creature c : new ArrayList<>(creatures)) {
            c.takeTurn(world);
        }
    }

    public char getSymbol() {
        if (creatures.isEmpty()) {
            return '.';
        }

        return creatures.get(0).getSymbol();
    }
}
