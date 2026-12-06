package ecosystem;

public class Flower extends Plant {

    public Flower(String name) {
        super(name, "Flower", 80);

        perennial = false;
        woody = false;
        evergreen = false;
        flowering = true;

        growthType = "Short";
        leafType = "Deciduous leaves";

        reproduction.add(new Reproduction("Seeds"));
        reproduction.add(new Reproduction("Cloning"));
    }

    @Override
    public char getSymbol() {
        return 'P';
    }
}
