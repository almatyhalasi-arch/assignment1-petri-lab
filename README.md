# Petri Lab: Grow Your First Colony

## 1. Overview
Petri Lab is a Java console simulation of a microbial colony growing inside a Petri dish over discrete time steps (ticks). The `Microbe` class encapsulates each organism's name, species, energy, size, generation, and life status, validating every input so invalid values can never corrupt its state. The `PetriDish` class manages a colony in a fixed-size array, advancing each tick through metabolism, binary division, and cleanup of dead microbes. The project also includes a `Main` driver demonstrating validation, colony growth, and starvation, along with a `PetriTests` suite verifying normal, boundary, and invalid cases.

## 2. How to Compile and Run
```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

### `Main` Output
![Main Output](docs/screenshots/main-output.jpg)

### `PetriTests` Output
![PetriTests Output](docs/screenshots/tests-output.jpg)

## 4. Questions & Reflection
- **Why are there no setters for `species`, `energy`, and `generation`?**
  These fields represent core invariants that external code should never change directly. A microbe's `species` is permanent once created (`final`), while `energy` and `generation` must only change through controlled biological actions (`eat()`, `live()`, and `divide()`). Leaving out setters ensures energy stays within 0–100 (and dead microbes cannot be revived) and generation only increments when a parent actually divides.

- **Why does `tick()` save `before`, even though a daughter (`energy <= 50`) could not divide in its first tick anyway?**
  Saving `int before = count` fixes the boundary of the original microbes present at the start of the tick, so newly added daughters placed at indexes `>= before` are not visited during the same tick. It also keeps the simulation logic safe and clean against future rule changes (for example, if the division threshold were lowered) so a newborn microbe will never live or divide on the exact tick it was born.

- **One bug you met and how you fixed it:**
  At first, the project would not compile or run in IntelliJ IDEA because `Microbe.java` had accidentally been placed inside a folder named `src/Microbe.java/` (and the `.iml` module file was missing), and the 2-argument constructor `Microbe(String, String)` had been omitted. I moved `Microbe.java` directly into `src/`, restored `assignment1-petri-lab.iml` so `src/` is marked as Sources Root, added the missing 2-argument constructor using `this(name, species, 50, 1.0);`, and verified everything with `javac -d out src/*.java`, `Main`, and `PetriTests`.

## 5. AI Use
- **Tool:** Gemini
- **Purpose:** Used as a tutor/teacher to understand the assignment specification and Java OOP concepts, troubleshoot IntelliJ IDEA project structure and compilation issues, review code against the spec, write and check `PetriTests`, and generate PlantUML syntax for the UML class diagram.
- **Parts touched:**
  - `src/Microbe.java`: added the missing 2-argument constructor and fixed indentation around `eat()`.
  - `src/PetriTests.java`: helped write and verify the 12 test cases (normal, boundary, and invalid).
  - Project files & docs: fixed `.gitignore`, `assignment1-petri-lab.iml`, drafted PlantUML syntax for `docs/classes.png`, and helped organize and write `README.md`.
- **Notes:** IDE AI code completion was not used.
