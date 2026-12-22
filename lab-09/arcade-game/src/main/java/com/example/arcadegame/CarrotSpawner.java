package com.example.arcadegame;

import javax.swing.SwingUtilities;
import java.net.*;
import java.io.*;

public class CarrotSpawner extends Thread {
    private final Ecosystem eco;

    public CarrotSpawner(Ecosystem eco) {
        this.eco = eco;
        setDaemon(true);
    }

    public void run() {
        while (!isInterrupted()) {
            try {
                URL url = URI.create(
                    "https://www.random.org/cgi-bin/randbyte?nbytes=4&format=h"
                ).toURL();

                URLConnection conn = url.openConnection();
                conn.setConnectTimeout(3000);
                conn.setReadTimeout(3000);

                try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()))) {

                    int[] p = ArcadeGame.spawnPosition(
                        reader.readLine(), eco.width, eco.height);

                    SwingUtilities.invokeLater(() -> {
                        if (!eco.gameOver && eco.carrots.size() < 30)
                            eco.carrots.add(new Carrot(p[0], p[1]));
                    });
                }
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> {
                    if (!eco.gameOver) eco.spawnCarrot();
                });
            }

            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
