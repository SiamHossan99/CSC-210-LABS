package ecosystem;

public abstract class Creature implements TurnTaker {

    protected String name;
    protected String species;
    protected int x;
    protected int y;
    protected int energy;

    public Creature(String name, String species) {
        this(name, species, 100);
    }

    public Creature(String name, String species, int energy) {
        this.name = name;
        this.species = species;
        this.energy = energy;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void changeEnergy(int amount) {
        energy = Math.max(0, energy + amount);
    }

    public abstract void takeTurn(World world);

    public abstract char getSymbol();

    public String toString() {
        return name + " (" + species + ") Energy: " + energy;
    }
}
