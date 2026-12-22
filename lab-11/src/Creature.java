import java.util.Random;

/**
 * Six-digit genome (each position is an ASCII digit 0-9):
 * 0 speed: 0-9, decoded to 1-4 movement attempts per turn (1 + digit/3).
 * 1 diet: 0-4 plant-first, 5-9 prey-first, when both are available.
 * 2-3 reproduction: 00-99, mapped linearly to 30-100 energy units.
 * 4 metabolism: 0-9, adds 0.35 energy units per turn per digit.
 * 5 efficiency: 0-9, increases energy recovered from food by 0.4 per digit.
 * Raw genes are read only by decoders; behavior uses decoded values.
 */
public abstract class Creature {
    private final String dna;
    double energy;
    int age;
    int x, y;
    boolean alive = true;
    protected Creature(String dna, double energy, int x, int y) {
        if (dna == null || !dna.matches("[0-9]{6}"))
            throw new IllegalArgumentException("DNA must be six digits");
        this.dna = dna; this.energy = energy; this.x = x; this.y = y;
    }
    public String getDna() { return dna; }
    private int digit(int i) { return Character.digit(dna.charAt(i), 10); }
    public int speed() { return digit(0); }
    public int movementSteps() { return 1 + speed()/3; }
    public int dietPreference() { return digit(1); }
    public int reproductionThreshold() { return 30 + (10*digit(2)+digit(3))*70/99; }
    public int metabolism() { return digit(4); }
    public int efficiency() { return digit(5); }
    public static String randomDna(Random rng) {
        StringBuilder dna = new StringBuilder();
        for(int i=0;i<6;i++) dna.append(rng.nextInt(10));
        return dna.toString();
    }
    public static String mutate(String dna, double rate, Random rng) {
        if (!dna.matches("[0-9]{6}") || rate<0 || rate>1 || Double.isNaN(rate))
            throw new IllegalArgumentException("Invalid DNA or mutation rate");
        StringBuilder child = new StringBuilder(dna);
        for(int i=0;i<child.length();i++)
            if(rng.nextDouble()<rate) child.setCharAt(i,(char)('0'+rng.nextInt(10)));
        return child.toString();
    }
    public abstract String species();
    public abstract Creature offspring(String dna, double energy, int x, int y);
    public void takeTurn(World world) {
        age++;
        if(age>World.MAX_AGE) { alive=false; return; }
        energy -= 1.0 + 0.35*metabolism() + 0.30*speed();
        if(energy<=0) { alive=false; return; }
        boolean ate = world.feed(this);
        for(int attempt=0;attempt<movementSteps() && !ate;attempt++) {
            energy -= 0.35;
            if(energy<=0) { alive=false; return; }
            world.move(this);
            ate=world.feed(this);
        }
        if(energy>=reproductionThreshold()) world.reproduce(this);
    }
    public String stats() {
        return String.format("%s  DNA: %s%nEnergy: %.1f | Age: %d%nSpeed: %d (%d moves) | Diet: %d (%s)%nThreshold: %d | Metabolism: %d%nEfficiency: %d",
            species(),dna,energy,age,speed(),movementSteps(),dietPreference(),
            dietPreference()<5?"plant-first":"prey-first",reproductionThreshold(),metabolism(),efficiency());
    }
}
