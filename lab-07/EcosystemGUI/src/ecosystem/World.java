package ecosystem;

public class World implements TurnTaker {

    private Tile[][] tiles;
    private int rows;
    private int cols;
    private int turn = 0;

    public World(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;

        tiles = new Tile[rows][cols];

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                tiles[y][x] = new Tile();
            }
        }
    }

    public Tile getTile(int x, int y) {
        return tiles[y][x];
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    public int getTurn() {
        return turn;
    }

    public void addCreature(Creature c, int x, int y) {
        c.setPosition(x, y);
        tiles[y][x].addCreature(c);
    }

    public int countCreatures() {
        int count = 0;

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                count += tiles[y][x].getCreatures().size();
            }
        }

        return count;
    }

    public void takeTurn() {
        turn++;

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                tiles[y][x].takeTurn(this);
            }
        }
    }

    @Override
    public void takeTurn(World world) {
        takeTurn();
    }

    public void printWorld() {
        System.out.println("Turn: " + turn);

        for (int y = 0; y < rows; y++) {
            for (int x = 0; x < cols; x++) {
                System.out.print(tiles[y][x].getSymbol());
            }

            System.out.println();
        }

        System.out.println("Creatures: " + countCreatures());
    }
}
