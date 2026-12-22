import java.nio.file.*;
import java.util.Random;
public class SmokeTest {
    private static void check(boolean condition,String message) {
        if(!condition) throw new AssertionError(message);
    }
    public static void main(String[] args) throws Exception {
        Random rng=new Random(1);
        Creature c=new Rabbit("849903",100,0,0);
        check(c.speed()==8 && c.movementSteps()==3,"speed decoding");
        check(c.dietPreference()==4 && c.reproductionThreshold()==100,"gene decoding");
        check(c.metabolism()==0 && c.efficiency()==3,"metabolism/efficiency");
        check(Creature.randomDna(rng).matches("[0-9]{6}"),"random DNA");
        check(Creature.mutate(c.getDna(),0,rng).equals(c.getDna()),"zero mutation rate");
        check(Creature.mutate(c.getDna(),1,rng).matches("[0-9]{6}"),"mutation alphabet");
        World a=new World(42,0.075),b=new World(42,0.075);
        for(int i=0;i<500;i++){a.step();b.step();}
        check(a.csvRow().equals(b.csvRow()),"determinism");
        check(a.population()>0,"survival");
        int counted=0;
        for(int y=0;y<World.HEIGHT;y++)for(int x=0;x<World.WIDTH;x++)
            for(Creature member:a.tile(x,y).creatures()){
                check(member.x==x && member.y==y && member.energy>0 && member.alive,"tile membership");
                counted++;
            }
        check(counted==a.population(),"population and tiles agree");
        World initial=new World(1,0,Path.of("initial-state-example.csv"));
        check(initial.population()==4,"optional DNA loading");
        check(initial.creatures().get(0).getDna().equals("214805"),"explicit DNA");
        check(initial.creatures().get(1).getDna().matches("[0-9]{6}"),"optional DNA");
        System.out.println("PASS: DNA, mutation, seeded 500-turn simulation, tile membership, optional DNA file");
    }
}
