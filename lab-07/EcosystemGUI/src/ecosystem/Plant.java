package ecosystem;

import java.util.ArrayList;

public abstract class Plant extends Creature {

    protected boolean perennial;
    protected boolean woody;
    protected boolean evergreen;
    protected boolean flowering;

    protected String growthType;
    protected String leafType;
    protected String phase = "Growing";

    protected ArrayList<Reproduction> reproduction =
            new ArrayList<>();

    public Plant(String name, String species) {
        super(name, species);
    }

    public Plant(String name, String species, int energy) {
        super(name, species, energy);
    }

    public void grow() {
        grow(2);
    }

    public void grow(int amount) {
        changeEnergy(amount);
    }

    @Override
    public void takeTurn(World world) {

        Tile tile = world.getTile(getX(), getY());

        if (tile.getWater() > 10 &&
            tile.getNutrient() > 5 &&
            tile.getTemperature() > 5) {

            grow();

            tile.setWater(tile.getWater() - 1);
            tile.setNutrient(tile.getNutrient() - 1);

        } else {
            changeEnergy(-1);
        }

        if (flowering) {
            int stage = world.getTurn() % 30;

            if (stage < 10) {
                phase = "Growing";
            } else if (stage < 20) {
                phase = "Flowering";
            } else {
                phase = "Fruit";
            }
        }
    }

    @Override
    public String toString() {
        return super.toString() + " Phase: " + phase;
    }
}
