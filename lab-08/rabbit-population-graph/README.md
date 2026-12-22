# Rabbit Population Graph

A line plot of the logistic map `x(n+1) = r * x(n) * (1 - x(n))`.  Type a
growth rate `r` and an initial population `x0`, press Draw, and watch the
rabbit population die out, settle, oscillate or turn chaotic as `r` moves
towards 4.  The slider sets how many generations are plotted.

## Requirements

JDK 17 or later and Maven.  Run every command from this directory
(`labs/lab-08/rabbit-population-graph/`).

## Build and run

```bash
mvn package
java -jar target/rabbit-population-graph.jar
```

or, without building a jar:

```bash
mvn compile exec:java
```

## Running the tests

```bash
mvn test
```

The tests exercise the `model` package headless: the formula, orbit length,
extinction below `r = 1`, the fixed point `1 - 1/r`, the 2-cycle at `r = 3.2`
and the sensitivity to tiny changes at `r = 3.9`.

## Project layout

```
pom.xml                                   Maven build; artifactId rabbit-population-graph
src/main/java/com/example/rabbitgraph/
  RabbitPopulationGraph.java              the window: main(), text fields, slider, Draw button
  model/LogisticMap.java                  next() and orbit(): the logistic map, no Swing
  gui/PopulationPanel.java                the line plot: updateSimulation() then repaint()
src/test/java/com/example/rabbitgraph/model/   JUnit 5 tests of the model package
```
