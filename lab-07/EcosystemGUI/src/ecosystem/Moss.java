package ecosystem;

public class Moss extends Plant {

    public Moss(String name) {
        super(name, "Moss", 60);

        perennial = true;
        woody = false;
        evergreen = true;
        flowering = false;

        growthType = "Ground covering";
        leafType = "Tiny leaves";

        reproduction.add(new Reproduction("Spores"));
    }

    @Override
    public char getSymbol() {
        return 'S';
    }
}
