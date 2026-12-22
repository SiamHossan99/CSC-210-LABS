package com.example.arcadegame;

import java.awt.Rectangle;
import java.util.*;

public class Ecosystem {
    final int width = 800;
    final int height = 600;

    Wolf wolf = new Wolf(400, 300);
    List<Rabbit> rabbits = new ArrayList<>();
    List<Carrot> carrots = new ArrayList<>();

    Random random = new Random();
    int score = 0; Fungus fungus = new Fungus(550, 300); boolean gameOver = false;

    public Ecosystem() {
        for (int i = 0; i < 5; i++) {
            rabbits.add(new Rabbit(
                random.nextInt(width - 20),
                random.nextInt(height - 20)));
        }
    }

    public void spawnCarrot() {
        if (carrots.size() < 30) {
            carrots.add(new Carrot(
                random.nextInt(width - 10),
                random.nextInt(height - 10)));
        }
    }

    public void update(InputHandler input) {
        if (input.up) wolf.y -= 5;
        if (input.down) wolf.y += 5;
        if (input.left) wolf.x -= 5;
        if (input.right) wolf.x += 5;

        wolf.x = Math.max(0,
            Math.min(width - wolf.size, wolf.x));
        wolf.y = Math.max(0,
            Math.min(height - wolf.size, wolf.y));

        for (Rabbit r : rabbits) {
            r.move(width, height);
        }

        Iterator<Rabbit> ri = rabbits.iterator();
        while (ri.hasNext()) {
            Rabbit r = ri.next();
            if (collides(wolf.x, wolf.y, wolf.size,
                         r.x, r.y, r.size)) {
                ri.remove();
                score++;
            }
        }

        List<Rabbit> babies = new ArrayList<>();
        Iterator<Carrot> ci = carrots.iterator();

        while (ci.hasNext()) {
            Carrot c = ci.next();

            for (Rabbit r : rabbits) {
                if (collides(r.x, r.y, r.size,
                             c.x, c.y, c.size)) {
                    babies.add(new Rabbit(r.x+10, r.y+10));
                    ci.remove();
                    break;
                }
            }
        }

        rabbits.addAll(babies); carrots.removeIf(fungus::eatsCarrot); if (fungus.eatsWolf(wolf)) gameOver = true;
    }

    static boolean collides(int x1, int y1, int s1,
                            int x2, int y2, int s2) {
        return new Rectangle(x1,y1,s1,s1)
            .intersects(new Rectangle(x2,y2,s2,s2));
    }
}
