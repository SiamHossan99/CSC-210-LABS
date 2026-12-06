package ecosystem;

public class Mammal extends Creature {

    public Mammal(String name) {
        super(name, "Mammal");
    }

    @Override
    public void takeTurn(World world) {

        Tile tile = world.getTile(getX(), getY());

        if (tile.getWater() > 10 &&
            tile.getTemperature() > 5) {

            changeEnergy(-1);

            for (Creature c : tile.getCreatures()) {
                if (c instanceof Plant && c.getEnergy() > 0) {
                    changeEnergy(3);
                    c.changeEnergy(-2);
                    break;
                }
            }

        } else {
            changeEnergy(-3);
        }
    }

    @Override
    public char getSymbol() {
        return 'M';
    }
}
