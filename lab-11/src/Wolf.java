public final class Wolf extends Creature {
    public Wolf(String dna,double energy,int x,int y) { super(dna,energy,x,y); }
    public String species() { return "Wolf"; }
    public Creature offspring(String dna,double energy,int x,int y) {
        return new Wolf(dna,energy,x,y);
    }
}
