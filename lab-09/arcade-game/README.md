# Arcade Game — the step-15 starting point

`ArcadeGame.java` is a small Swing arcade game: you steer a wolf with the
arrow keys, five rabbits bounce around the field, a carrot appears every two
seconds (positioned by random.org when the network allows, otherwise by
`java.util.Random`), a rabbit that reaches a carrot reproduces, and the wolf
scores by catching rabbits.  Everything — the window, the key handling, the
game loop, the `Wolf`/`Rabbit`/`Carrot` classes and the carrot-spawning
thread — is in that one file, on purpose.

**This project is the starting point for step 15 of Lab 09; your job is to
break this file into the classes the lab names:** `InputHandler`, `Wolf`,
`Carrot`, `Rabbit` and `Ecosystem` (then add a `Fungus` that eats wolves and
carrots, and sprite sheets that animate the wolves and rabbits).  Give each
class its own file in `src/main/java/com/example/arcadegame/`, keep
`mvn package` building and `java -jar target/arcade-game.jar` playable at
every step, and move or add tests for whatever you pull out.

## Requirements

JDK 17 or later and Maven.  Run every command from this directory
(`labs/lab-09/arcade-game/`).  No network is needed: without one the carrots
simply come from `java.util.Random`.

## Build and run

```bash
mvn package
java -jar target/arcade-game.jar
```

or, without building a jar:

```bash
mvn compile exec:java
```

## Running the tests

```bash
mvn test
```

Only two pieces of the game can be tested without a window, and both are
small static helpers in `ArcadeGame`: `collides(...)`, the square-overlap
test behind "wolf eats rabbit" and "rabbit eats carrot" (overlap counts,
merely touching does not), and `spawnPosition(...)`, which turns random.org's
`"3a 9f 00 c4"` reply into a carrot position inside the field (and throws on
a bad reply, which is what makes the spawner fall back to `Random`).
`ArcadeGameTest` covers those; it never constructs the game, because that
would start the timer and the network thread.  A passing run ends with:

```
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

When your refactor moves these helpers (into `Ecosystem`, or a spawner
class), move the tests with them, and add tests for what becomes testable —
`Rabbit.move` bouncing off the edges is a good first candidate once `Rabbit`
no longer needs the game's shared `Random`.

## Project layout

```
pom.xml                                        Maven build; artifactId arcade-game
src/main/java/com/example/arcadegame/
  ArcadeGame.java                              the whole game, one file: panel + game loop +
                                               KeyListener + inner Wolf, Rabbit, Carrot, CarrotSpawner
  package-info.java                            what the package is for
src/test/java/com/example/arcadegame/
  ArcadeGameTest.java                          collides() and spawnPosition()
```

The game loads no images or data files.  The sprite sheets step 15(g) asks
for are in `../sketches/resources/` (`sprite.png`, `spriteSheet.png`; see
`../sketches/SpriteLoader.java` and `SpriteAnimationPanel.java` for how to
load and animate them).  Copy the ones you use into `src/main/resources/` and
load them with `getClass().getResource("/spriteSheet.png")` so the jar
carries them.
