/**
 * Wolf vs. Rabbits — the arcade game that Lab 09's step 15 asks you to
 * refactor.
 *
 * <p>Right now the whole game is {@link com.example.arcadegame.ArcadeGame}:
 * one Swing panel that is also the game loop, the key handler, and the home
 * of the {@code Wolf}, {@code Rabbit}, {@code Carrot} and
 * {@code CarrotSpawner} inner classes.  Your job in step 15 is to turn it
 * into {@code InputHandler}, {@code Wolf}, {@code Carrot}, {@code Rabbit}
 * and {@code Ecosystem}, each in its own file in this package (and then to
 * add a {@code Fungus} and animated sprite sheets).  Keep {@code mvn package}
 * building as you go; the tests in {@code src/test/java} cover the two
 * helpers that need no window and should move with them.
 */
package com.example.arcadegame;
