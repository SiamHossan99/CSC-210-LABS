package com.example.arcadegame;

import javax.swing.*;
import java.awt.*;

public class ArcadeGame extends JPanel {

    int frame = 0; Ecosystem ecosystem = new Ecosystem();
    InputHandler input = new InputHandler();

    public ArcadeGame() {
        setPreferredSize(new Dimension(800, 600));
        setBackground(new Color(0, 150, 0));
        setFocusable(true);
        addKeyListener(input);

        new Timer(30, e -> {
            if (!ecosystem.gameOver) {
                ecosystem.update(input); frame = (frame + 1) % 16;
            }
            repaint();
        }).start();

        new CarrotSpawner(ecosystem).start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Wolf w = ecosystem.wolf;

        if (!ecosystem.gameOver) {
            g.setColor(Color.DARK_GRAY);
            SpriteSheets.draw(g, SpriteSheets.WOLF, w.x, w.y, w.size, frame/4);
        }

        g.setColor(Color.WHITE);
        for (Rabbit r : ecosystem.rabbits) {
            SpriteSheets.draw(g, SpriteSheets.RABBIT, r.x, r.y, r.size, frame/4);
        }

        g.setColor(Color.ORANGE);
        for (Carrot c : ecosystem.carrots) {
            g.fillRect(c.x, c.y, c.size, c.size);
        }

        Fungus f = ecosystem.fungus;
        g.setColor(Color.MAGENTA);
        g.fillOval(f.x, f.y, f.size, f.size);

        g.setColor(Color.WHITE);
        g.drawString("Score: " + ecosystem.score, 10, 20);
        g.drawString("Rabbits: " + ecosystem.rabbits.size(), 10, 40);
        g.drawString("Carrots: " + ecosystem.carrots.size(), 10, 60);

        if (ecosystem.gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Over - Fungus ate the wolf!", 130, 280);
        }
    }

    static boolean collides(int x1, int y1, int s1,
                            int x2, int y2, int s2) {
        return Ecosystem.collides(x1,y1,s1,x2,y2,s2);
    }

    static int[] spawnPosition(String line, int width, int height) {
        String hex = line.replaceAll("\\s+", "");
        return new int[] {
            Integer.parseInt(hex.substring(0,4),16) % (width-10),
            Integer.parseInt(hex.substring(4,8),16) % (height-10)
        };
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Wolf vs Rabbits");
            ArcadeGame game = new ArcadeGame();
            frame.add(game);
            frame.pack();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            game.requestFocusInWindow();
        });
    }
}
