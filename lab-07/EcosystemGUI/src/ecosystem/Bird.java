package ecosystem;

public class Bird extends Creature {

    public Bird(String name) {
        super(name, "Bird");
    }

    @Override
    public void takeTurn(World world) {

        Tile tile = world.getTile(getX(), getY());

        if (tile.getTemperature() > 10 &&
            tile.getWater() > 5) {

            changeEnergy(1);

            for (Creature c : tile.getCreatures()) {
                if (c instanceof Plant && c.getEnergy() > 0) {
                    changeEnergy(2);
                    c.changeEnergy(-1);
                    break;
                }
            }

        } else {
            changeEnergy(-2);
        }
    }

    @Override
    public char getSymbol() {
        return 'B';
    }
}
