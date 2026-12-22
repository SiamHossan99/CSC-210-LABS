# Lab 10 Sketches

## Directory Structure

```
lab-10/
  sketches/          ← Swing/plain-Java programs (compile with javac)
  javafx/            ← JavaFX programs (build with Maven)
    pom.xml
    src/main/java/
    data/            ← test.mp4
```

The networked games, database examples, and 3D/4D plotting programs that used
to live here have moved to `enrichment/stretch-lab-networks-databases/`
(optional, extra credit).

---

## Compiling and Running Swing / Plain-Java Programs

### CirclePlotter, SquarePlotter, SquarePlotterAdvanced
```
javac CirclePlotter.java
java CirclePlotter
```

---

## Compiling and Running JavaFX Programs

JavaFX programs live in `lab-10/javafx/` and are built with Maven.
No need to download a JavaFX SDK or set `--module-path` by hand — Maven
handles dependencies automatically.

### Prerequisites
- Java 22+ (the JDK you installed in Lab 01 is fine; JavaFX 24, which Maven pulls in, requires JDK 22 or newer)
- Maven 3.6+ (`mvn -version` to check)

### Build (compile all JavaFX programs at once)
```
cd lab-10/javafx
mvn compile
```

### Run each program
```
mvn javafx:run                                  # HelloJavaFX (default)
mvn javafx:run -DmainClass=VideoPlayer
```

### Sample data files
The test video is in `javafx/data/`. When a file-picker dialog opens,
navigate there to load it.
