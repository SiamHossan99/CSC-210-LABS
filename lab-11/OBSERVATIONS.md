Hours spent: 2 hour

# Lab 11 — The Evolving Ecosystem

Name: Siam Hossan

## Project baseline

The earlier Lab 05 and Lab 07 source files were unavailable, so this is a
standalone replacement with the same central design: Creature, Tile, World,
takeTurn(), a Swing grid, Step/Play buttons, and a tile-inspection sidebar.
It is not a modification of the original Lab 05/07 files. The model was
compiled and exercised using Java 21. The attached CSVs are actual simulation
outputs from 500 turns, not hand-entered values.

## 1. Which genes converged, and when?

Population and mean decoded genes (baseline, seed 42, food regeneration 0.075):

| Turn | Population | Speed | Diet | Threshold | Metabolism | Efficiency |
|---:|---:|---:|---:|---:|---:|---:|
| 0 | 40 | 5.10 | 4.53 | 68.63 | 4.90 | 4.50 |
| 100 | 156 | 2.50 | 2.45 | 66.73 | 1.40 | 6.90 |
| 200 | 269 | 0.30 | 2.16 | 60.01 | 1.08 | 7.03 |
| 300 | 266 | 0.14 | 2.08 | 57.65 | 1.10 | 6.66 |
| 500 | 265 | 0.10 | 2.92 | 53.60 | 1.01 | 6.80 |

Speed and metabolism approached low values by about turn 200. Across turns
451–500, average speed ranged from 0.07 to 0.24 and metabolism from 0.99 to
1.08. Efficiency rose toward 7 by turn 100 and fluctuated near 6.8 at the end.
The threshold continued to decline and the diet mean moved upward late in the
run, so neither achieved complete convergence. This is a finite stochastic
experiment, not proof of permanent convergence.

## 2. Why did these values win?

Higher speed directly increases living costs and allows more movement
attempts; each actual move costs additional energy. Low metabolism also
reduces the cost per turn. Lower-cost animals retained more energy for
survival and reproduction. Food efficiency increases energy gained when
eating, which may explain its increase. A lower reproduction threshold makes
reproduction possible sooner but leaves less energy per offspring. The
baseline ended with 265 wolves and no rabbits: predation and the ability of
wolves to fall back on plant food can favor wolves in this particular model.
These are explanations consistent with the rules, not controlled causal
proof for every individual gene.

## 3. Environmental perturbation

I compared regeneration probability 0.075 to 0.035 using the same seed (42),
initial population size (40), mutation rate (0.05), movement costs, and 500
turns. This is the only parameter changed.

| Turn 500 metric | Baseline | Scarcer food |
|---|---:|---:|
| Population | 265 | 104 |
| Mean speed gene | 0.10 | 0.93 |
| Mean diet gene | 2.92 | 7.11 |
| Mean reproduction threshold | 53.60 | 51.94 |
| Mean metabolism gene | 1.01 | 0.19 |
| Mean efficiency gene | 6.80 | 5.34 |

With less food, population was smaller and average metabolism became even
lower. Mean diet was higher, and speed was higher than in the baseline.
Both runs ended with only wolves, so the ending diet difference does not
prove that prey was still available or that a high diet gene itself was the
cause of success; inherited associations with other genes, earlier predation,
and random drift can also contribute. The experiment illustrates that fitness
depends on the environmental conditions and interactions, not on one universally
best genome.

## 4. GUI DNA inspection

Click a tile to see every occupying creature's species, six-digit DNA,
energy, age, raw speed gene and decoded movement steps, diet preference,
reproduction threshold, metabolism and food efficiency.

![Actual Swing panel rendered from the turn-500 baseline state](gui-screenshot.png)

The image was captured by rendering the actual Swing panel offscreen from the
completed baseline state. To provide an interactive screenshot from your own
Mac as well, run the GUI, play or step, click an occupied tile, and replace
this PNG with a screenshot of that window.

## Reproducibility

- Baseline: `java -cp out Main run 500 0.075 42 evolution.csv gui-screenshot.png`
- Perturbation: `java -cp out Main run 500 0.035 42 evolution-scarce.csv`
- Each file contains a header and 501 rows covering turns 0 through 500.
- The course-supplied check script was not included in the available files.
  The included SmokeTest checks DNA, determinism and tile membership.
