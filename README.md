# Petri Lab: Grow Your First Colony

## 1. What the program does

The program simulates a colony of microbes in a Petri dish. A `Microbe` eats, burns energy every tick, divides when its energy is at least 80, and dies when its energy reaches 0. A `PetriDish` keeps microbes in a fixed-size array, feeds them, moves time forward one tick at a time and removes dead microbes. `Main` runs an 8-tick simulation with two species and prints a report after every tick. `PetriTests` checks normal, boundary and invalid cases of both classes.

## 2. How to compile and run

Requires Java 17 or newer. From the project root:

```bash
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

## 3. Screenshots

Main output (start and end):

![Main output, start](docs/screenshots/main-start.png)
![Main output, end](docs/screenshots/main-end.png)

All tests passing:

![Tests output](docs/screenshots/tests-output.png)

Class diagram:

![Class diagram](docs/classes.png)

## 4. Questions

**Why is there no setter for `species`, `energy` and `generation`?**

These values must follow rules, and a setter would let any code break them. Energy must always stay between 0 and 100, but a setter like `setEnergy(5000)` could put a wrong value in. Energy should change only through `eat()`, `live()` and `divide()`, because these methods keep it in range and also update `alive`. Generation is set once when a microbe is born (1 for a new one, parent's generation + 1 for a daughter), so changing it later would make the family history wrong. Species never changes during the life of a microbe, so it is also `final`.

**Why does `tick()` save `before`, even though a daughter (energy ≤ 50) could not divide in its first tick anyway?**

During the division loop, new daughters are added to the end of the array, so `count` grows. If the loops went up to `count`, they would also process the daughters born in this same tick: they would call `live()` and `divide()` in the tick they were born. `before` remembers how many microbes there were at the start of the tick, so only those microbes live and divide, and daughters start acting from the next tick. A daughter with energy ≤ 50 cannot divide anyway, but she would still lose energy by `live()` in her first tick, and the loop would depend on a changing `count`, which is a bug waiting to happen if the rules change.

**One bug I met and how I fixed it**

While working on `strongest()`, I first compared energies with `>=`. The code compiled and `Main` looked fine, but the test `strongest returns first on tie` in `PetriTests` printed `FAIL`. With `>=`, when two living microbes have the same energy, the later one replaces the earlier one, so the method returned the last microbe of the tie instead of the first one, as the specification says. I changed the comparison to a strict `>`, so `best` is replaced only by a microbe with strictly more energy and the first one stays. After that all tests passed again (`failed: 0`).

**AI use**

AI helped me a lot with lab. It was involved in all of the src files, helped to link intellij to github to send commits from ide to repo directly and also helped with compiling errors.