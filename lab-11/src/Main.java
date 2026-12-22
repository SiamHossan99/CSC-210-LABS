import java.nio.file.Path;
public class Main {
    public static void main(String[] args) throws Exception {
        if(args.length==0 || args[0].equals("gui")) {
            EcosystemGUI.launch(); return;
        }
        if(args[0].equals("run")) {
            int turns=args.length>1?Integer.parseInt(args[1]):500;
            double food=args.length>2?Double.parseDouble(args[2]):0.075;
            long seed=args.length>3?Long.parseLong(args[3]):42;
            Path output=Path.of(args.length>4?args[4]:"evolution.csv");
            World world=args.length>6?new World(seed,food,Path.of(args[6])):new World(seed,food);
            world.run(turns,output);
            System.out.println(World.HEADER);
            System.out.println(world.csvRow());
            System.out.println("Rabbits: "+world.rabbitCount()+", wolves: "+world.wolfCount());
            if(args.length>5&&!args[5].equals("-")) EcosystemGUI.screenshot(world,Path.of(args[5]));
        } else throw new IllegalArgumentException("Use gui or run [turns] [foodRate] [seed] [csv] [png or -] [initial-state.csv]");
    }
}
