public final class Rabbit extends Creature {
    public Rabbit(String dna,double energy,int x,int y) { super(dna,energy,x,y); }
    public String species() { return "Rabbit"; }
    public Creature offspring(String dna,double energy,int x,int y) {
        return new Rabbit(dna,energy,x,y);
    }
}
