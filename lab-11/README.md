# Lab 11: The Evolving Ecosystem

Standalone Java/Swing replacement for the missing Lab 05/07 ecosystem. All
source files are in src/. No external libraries or Maven required. Use JDK
17+ (tested with Java 21).

## Run on macOS or Linux

From this folder in a terminal:
```sh
mkdir -p out
javac -d out src/*.java
java -cp out SmokeTest
java -cp out Main gui
```

Click Step or Play, and select a grid tile to inspect its creatures' DNA.
Reset returns to the default starting world. The GUI logs its own history to
gui-evolution.csv; it does not overwrite the included baseline experiment.
Close the window to exit.

## Re-run the two experiments

```sh
java -cp out Main run 500 0.075 42 evolution.csv gui-screenshot.png
java -cp out Main run 500 0.035 42 evolution-scarce.csv
```

The optional arguments are turns, plant regeneration probability per tile per
turn, random seed, output CSV, screenshot PNG (or -), initial-state CSV.
For example, using the optional DNA column:
```sh
java -cp out Main run 500 0.075 42 custom-evolution.csv - initial-state-example.csv
```

The initial state header is species,x,y,energy,dna. A blank or absent DNA
column leads to a random genome. DNA must be exactly six digits. The baseline
and perturbation included in the project start with 40 seeded random genomes.

## Design

- Creature.java documents and decodes the six-digit genome and implements
  takeTurn(), random DNA, and independent per-digit mutation.
- Rabbit and Wolf preserve their species when producing offspring. Both can
  eat plants; wolves hunt rabbits, and rabbits may attack much weaker prey.
  Diet determines food choice when both options are available.
- World.java controls tile movement, plants, feeding, reproduction, death,
  mutation, and logging. Dead creatures and newborns are processed safely
  after the turn iteration.
- EcosystemGUI.java provides the Swing grid, Step/Play/Reset, DNA inspection,
  GUI-specific CSV logging, and deterministic offscreen screenshot support.
- SmokeTest.java tests core mechanisms without opening a window.
- OBSERVATIONS.md reports the measured results; enter actual hours before
  submitting. The course's own checker is not included because it was not
  supplied.
- CSV averages: speed, diet, metabolism, efficiency are gene digits; the
  threshold is the decoded energy threshold. Averages are zero if extinct.

## Before submission

1. Run the smoke test and GUI on your Mac.
2. Confirm the lab matches your instructor's expectations for a standalone
   replacement of the missing previous labs.
3. Enter your actual hours in OBSERVATIONS.md and optionally replace the
   rendered inspector PNG with an interactive screenshot from your Mac.
4. Commit the lab-11 folder (source, CSVs, README, observations, image) to your
   course repository. The compiled out/ directory is unnecessary.
