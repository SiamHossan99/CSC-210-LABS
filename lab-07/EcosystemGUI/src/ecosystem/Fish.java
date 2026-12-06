package ecosystem;

public class Fish extends Creature {

    public Fish(String name) {
        super(name, "Fish");
    }

    @Override
    public void takeTurn(World world) {

        Tile tile = world.getTile(getX(), getY());

        if (tile.getWater() >= 40 &&
            tile.getTemperature() >= 10 &&
            tile.getTemperature() <= 30) {

            changeEnergy(2);

            for (Creature c : tile.getCreatures()) {
                if (c instanceof Moss && c.getEnergy() > 0) {
                    changeEnergy(1);
                    c.changeEnergy(-1);
                    break;
                }
            }

        } else {
            changeEnergy(-3);
        }
    }

    @Override
    public char getSymbol() {
        return 'F';
    }
}
