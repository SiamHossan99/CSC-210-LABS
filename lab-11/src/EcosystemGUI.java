import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.*;
import java.nio.file.*;
import java.util.Locale;

public final class EcosystemGUI extends JPanel {
    private static final int CELL=27;
    private World world;
    private int selectedX=0,selectedY=0;
    private final JTextArea inspect=new JTextArea();
    private final JLabel status=new JLabel();
    private final JButton play=new JButton("Play"),step=new JButton("Step");
    private final Grid grid=new Grid();
    private final Timer timer;
    private BufferedWriter logger;
    public EcosystemGUI(World world, boolean log) {
        this.world=world;
        setLayout(new BorderLayout(12,12));
        setBorder(BorderFactory.createEmptyBorder(12,12,12,12));
        setBackground(new Color(240,244,248));
        JPanel toolbar=new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton reset=new JButton("Reset");
        toolbar.add(step);toolbar.add(play);toolbar.add(reset);toolbar.add(status);
        add(toolbar,BorderLayout.NORTH);
        add(grid,BorderLayout.CENTER);
        inspect.setEditable(false);inspect.setLineWrap(true);inspect.setWrapStyleWord(true);
        inspect.setFont(new Font(Font.MONOSPACED,Font.PLAIN,12));
        JScrollPane scroller=new JScrollPane(inspect);
        scroller.setPreferredSize(new Dimension(320,486));
        scroller.setBorder(BorderFactory.createTitledBorder("Tile inspector"));
        add(scroller,BorderLayout.EAST);
        add(new JLabel("Green: plants   |   White: rabbits   |   Orange: wolves   |   Blue outline: selected tile"),BorderLayout.SOUTH);
        timer=new Timer(50,e->advance());
        step.addActionListener(e->advance());
        play.addActionListener(e->{if(timer.isRunning()){timer.stop();play.setText("Play");}
                                    else {timer.start();play.setText("Pause");}});
        reset.addActionListener(e->{
            timer.stop();play.setText("Play");this.world=new World(42,0.075);
            if(log) startLog();chooseOccupied();refresh();
        });
        grid.addMouseListener(new MouseAdapter(){public void mouseClicked(MouseEvent e){
            int x=e.getX()/CELL,y=e.getY()/CELL;
            if(x<World.WIDTH && y<World.HEIGHT){selectedX=x;selectedY=y;refresh();}
        }});
        if(log) startLog();
        chooseOccupied();refresh();
    }
    private void chooseOccupied() {
        if(!world.creatures().isEmpty()) {
            Creature c=world.creatures().get(0);selectedX=c.x;selectedY=c.y;
        }
    }
    private void startLog(){
        try{
            if(logger!=null)logger.close();
            logger=Files.newBufferedWriter(Path.of("gui-evolution.csv"));
            logger.write(World.HEADER);logger.newLine();logRow();
        }catch(IOException ex){logger=null;status.setText("Unable to write GUI CSV");}
    }
    private void logRow(){
        if(logger!=null)try{
            logger.write(world.csvRow());logger.newLine();logger.flush();
        }catch(IOException ex){try{logger.close();}catch(IOException ignored){}logger=null;}
    }
    private void advance(){world.step();logRow();refresh();}
    private void refresh(){
        status.setText(String.format(Locale.US,"Turn: %d   Population: %d   Food: %.3f",
                                     world.turn(),world.population(),world.foodRate()));
        Tile t=world.tile(selectedX,selectedY);
        StringBuilder s=new StringBuilder("Tile ("+selectedX+", "+selectedY+")\nPlants: "+t.plants()+"\n\n");
        for(Creature c:t.creatures()) if(c.alive)s.append(c.stats()).append("\n\n");
        if(t.creatures().isEmpty())s.append("No creatures.");
        inspect.setText(s.toString());inspect.setCaretPosition(0);grid.repaint();
    }
    private final class Grid extends JPanel {
        Grid(){setPreferredSize(new Dimension(World.WIDTH*CELL,World.HEIGHT*CELL));}
        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            Graphics2D p=(Graphics2D)g.create();
            p.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
            for(int y=0;y<World.HEIGHT;y++)for(int x=0;x<World.WIDTH;x++){
                Tile t=world.tile(x,y);int px=x*CELL,py=y*CELL;
                p.setColor(t.plants()>0?new Color(105,165,105):new Color(42,81,68));
                p.fillRect(px,py,CELL,CELL);
                p.setColor(new Color(32,65,56));p.drawRect(px,py,CELL,CELL);
                int i=0;
                for(Creature c:t.creatures()){
                    if(!c.alive)continue;
                    int dx=(i%3)*7,dy=(i/3%3)*7;i++;
                    p.setColor(c instanceof Rabbit?Color.WHITE:new Color(245,155,63));
                    p.fillOval(px+3+dx,py+3+dy,8,8);
                }
            }
            p.setColor(new Color(72,167,255));p.setStroke(new BasicStroke(3));
            p.drawRect(selectedX*CELL+1,selectedY*CELL+1,CELL-2,CELL-2);
            p.dispose();
        }
    }
    public static void launch(){
        SwingUtilities.invokeLater(()->{
            JFrame f=new JFrame("Lab 11 — Evolving Ecosystem");
            EcosystemGUI panel=new EcosystemGUI(new World(42,0.075),true);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.setContentPane(panel);f.pack();f.setLocationRelativeTo(null);f.setVisible(true);
        });
    }
    public static void screenshot(World world,Path file) throws Exception {
        SwingUtilities.invokeAndWait(()->{
            EcosystemGUI panel=new EcosystemGUI(world,false);
            panel.setSize(panel.getPreferredSize());
            layoutAll(panel);
            BufferedImage image=new BufferedImage(panel.getWidth(),panel.getHeight(),BufferedImage.TYPE_INT_RGB);
            Graphics2D g=image.createGraphics();panel.printAll(g);g.dispose();
            try{ImageIO.write(image,"png",file.toFile());}
            catch(IOException ex){throw new UncheckedIOException(ex);}
        });
    }
    private static void layoutAll(Container c){
        c.doLayout();
        for(Component child:c.getComponents()) if(child instanceof Container)layoutAll((Container)child);
    }
}
