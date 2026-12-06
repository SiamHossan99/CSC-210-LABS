package ecosystem;

public class Tree extends Plant {

    public Tree(String name) {
        super(name, "Tree");

        perennial = true;
        woody = true;
        evergreen = true;
        flowering = false;

        growthType = "Tall";
        leafType = "Pine needles";

        reproduction.add(new Reproduction("Seeds"));
    }

    @Override
    public char getSymbol() {
        return 'T';
    }
}
