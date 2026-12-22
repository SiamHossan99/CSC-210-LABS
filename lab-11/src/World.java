import java.io.*;
import java.nio.file.*;
import java.util.*;

public final class World {
    public static final int WIDTH=24, HEIGHT=18, MAX_AGE=140;
    private final Tile[][] tiles = new Tile[HEIGHT][WIDTH];
    private final List<Creature> creatures = new ArrayList<>();
    private final List<Creature> newborns = new ArrayList<>();
    private final Random rng;
    private final double foodRate;
    private int turn;
    public World(long seed,double foodRate) {
        if(foodRate<0 || foodRate>1) throw new IllegalArgumentException("Food rate");
        this.foodRate=foodRate; rng=new Random(seed);
        for(int y=0;y<HEIGHT;y++) for(int x=0;x<WIDTH;x++) {
            tiles[y][x]=new Tile();
            if(rng.nextDouble()<0.45) tiles[y][x].plants=1;
        }
        for(int i=0;i<40;i++) {
            int x=rng.nextInt(WIDTH),y=rng.nextInt(HEIGHT);
            String dna=Creature.randomDna(rng);
            add(i<30 ? new Rabbit(dna,40,x,y) : new Wolf(dna,40,x,y));
        }
    }
    /** Optional state CSV: species,x,y,energy,dna. Omit DNA for random DNA. */
    public World(long seed,double foodRate,Path initialState) throws IOException {
        this(seed,foodRate);
        for(Creature c:creatures) tile(c.x,c.y).occupants.remove(c);
        creatures.clear();
        List<String> lines=Files.readAllLines(initialState);
        for(int i=1;i<lines.size();i++) {
            if(lines.get(i).isBlank()) continue;
            String[] row=lines.get(i).split(",",-1);
            if(row.length<4 || row.length>5)
                throw new IllegalArgumentException("Invalid row "+(i+1));
            int x=Integer.parseInt(row[1].trim()),y=Integer.parseInt(row[2].trim());
            double energy=Double.parseDouble(row[3].trim());
            if(x<0 || x>=WIDTH || y<0 || y>=HEIGHT || !Double.isFinite(energy) || energy<=0)
                throw new IllegalArgumentException("Invalid coordinates or energy on row "+(i+1));
            String dna=row.length==5&&!row[4].isBlank()?row[4].trim():Creature.randomDna(rng);
            Creature c=switch(row[0].trim().toLowerCase(Locale.ROOT)) {
                case "rabbit" -> new Rabbit(dna,energy,x,y);
                case "wolf" -> new Wolf(dna,energy,x,y);
                default -> throw new IllegalArgumentException("Unknown species: "+row[0]);
            };
            add(c);
        }
    }
    public long rabbitCount() { return creatures.stream().filter(c->c instanceof Rabbit).count(); }
    public long wolfCount() { return creatures.stream().filter(c->c instanceof Wolf).count(); }
    public Tile tile(int x,int y) { return tiles[y][x]; }
    public int turn() { return turn; }
    public int population() { return creatures.size(); }
    public double foodRate() { return foodRate; }
    public List<Creature> creatures() { return List.copyOf(creatures); }
    private void add(Creature c) { creatures.add(c); tile(c.x,c.y).occupants.add(c); }
    private Creature prey(Creature c, Tile t) {
        for(Creature other:t.occupants)
            if(other!=c && other.alive && other.getClass()!=c.getClass()
                && (c instanceof Wolf || other.energy<c.energy/2)) return other;
        return null;
    }
    public boolean feed(Creature c) {
        Tile t=tile(c.x,c.y);
        Creature p=prey(c,t);
        boolean meat=p!=null && (t.plants==0 || c.dietPreference()>=5);
        if(meat) {
            p.alive=false;
            c.energy+=Math.min(25,p.energy*0.55)+0.4*c.efficiency();
            return true;
        }
        if(t.plants>0) {
            t.plants--;
            c.energy+=(c instanceof Rabbit?15:12)+0.4*c.efficiency();
            return true;
        }
        return false;
    }
    public void move(Creature c) {
        // Random exploration; choose randomly among neighboring tiles, with
        // a preference for a tile that contains the preferred kind of food.
        int[][] dirs={{1,0},{-1,0},{0,1},{0,-1}};
        int bestX=c.x,bestY=c.y; double best=-Double.MAX_VALUE;
        for(int[] d:dirs) {
            int x=c.x+d[0],y=c.y+d[1];
            if(x<0||x>=WIDTH||y<0||y>=HEIGHT) continue;
            Tile t=tile(x,y);
            boolean plants=t.plants>0, meat=prey(c,t)!=null;
            double score=rng.nextDouble()+ (plants?(c.dietPreference()<5?2:1):0)
                +(meat?(c.dietPreference()>=5?2:1):0);
            if(score>best) { best=score;bestX=x;bestY=y; }
        }
        tile(c.x,c.y).occupants.remove(c);
        c.x=bestX;c.y=bestY;tile(c.x,c.y).occupants.add(c);
    }
    public void reproduce(Creature parent) {
        if(!parent.alive || parent.energy<parent.reproductionThreshold()) return;
        double share=parent.energy/2;
        parent.energy-=share;
        newborns.add(parent.offspring(Creature.mutate(parent.getDna(),0.05,rng),
                                     share,parent.x,parent.y));
    }
    public void step() {
        turn++;
        for(Tile[] row:tiles) for(Tile t:row)
            if(t.plants<3 && rng.nextDouble()<foodRate) t.plants++;
        List<Creature> order=new ArrayList<>(creatures);
        Collections.shuffle(order,rng);
        for(Creature c:order) if(c.alive) c.takeTurn(this);
        List<Creature> dead=new ArrayList<>();
        for(Creature c:creatures) if(!c.alive||c.energy<=0) dead.add(c);
        for(Creature c:dead) tile(c.x,c.y).occupants.remove(c);
        creatures.removeAll(dead);
        for(Creature child:newborns) add(child);
        newborns.clear();
    }
    public static final String HEADER="turn,population,avgSpeed,avgDiet,avgThreshold,avgMetabolism,avgEfficiency";
    public String csvRow() {
        int n=creatures.size();
        double speed=0,diet=0,threshold=0,metabolism=0,efficiency=0;
        for(Creature c:creatures) {
            speed+=c.speed();diet+=c.dietPreference();threshold+=c.reproductionThreshold();
            metabolism+=c.metabolism();efficiency+=c.efficiency();
        }
        double denom=Math.max(n,1);
        return String.format(Locale.US,"%d,%d,%.4f,%.4f,%.4f,%.4f,%.4f",
            turn,n,speed/denom,diet/denom,threshold/denom,metabolism/denom,efficiency/denom);
    }
    public void run(int steps,Path output) throws IOException {
        try(BufferedWriter writer=Files.newBufferedWriter(output)) {
            writer.write(HEADER);writer.newLine();writer.write(csvRow());writer.newLine();
            for(int i=0;i<steps;i++) {
                step();writer.write(csvRow());writer.newLine();
            }
        }
    }
}
