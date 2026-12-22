package com.example.arcadegame;

public class Fungus {
    int x, y, size = 35;

    public Fungus(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public boolean eatsWolf(Wolf wolf) {
        return Ecosystem.collides(
            x, y, size,
            wolf.x, wolf.y, wolf.size);
    }

    public boolean eatsCarrot(Carrot carrot) {
        return Ecosystem.collides(
            x, y, size,
            carrot.x, carrot.y, carrot.size);
    }
}
